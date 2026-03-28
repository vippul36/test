package com.sujit.WelcomeController;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class Welcome {
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Welcome Controller";
    }

    @GetMapping
    public String welcome2() {
        return "Welcome to Welcome Controller  2nd time";
    }
}
