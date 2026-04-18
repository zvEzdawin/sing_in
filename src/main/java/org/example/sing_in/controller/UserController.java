package org.example.sing_in.controller;

import org.example.sing_in.model.User;
import org.example.sing_in.repository.UserRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute("user") User user, Model model) {
        if (isBlank(user.getName()) || isBlank(user.getEmail()) || isBlank(user.getPassword())) {
            model.addAttribute("error", "Fill in all fields");
            model.addAttribute("user", user);
            return "register";
        }

        if (userRepository.existsByEmail(user.getEmail())) {
            model.addAttribute("error", "Email already registered");
            model.addAttribute("user", user);
            return "register";
        }

        try {
            userRepository.save(user);
            model.addAttribute("message", "User registered successfully");
            model.addAttribute("user", new User());
        } catch (DataIntegrityViolationException ex) {
            model.addAttribute("error", "Email already registered");
            model.addAttribute("user", user);
        }

        return "register";
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
