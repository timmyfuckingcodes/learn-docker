package sb.project.docker;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {


    @GetMapping("/homepage")
    public String greet(){
        return "Hello world";
    }
}
