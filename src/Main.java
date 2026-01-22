import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.stream.IntStream;


interface Learner {
    void learn();
}

class Student implements Learner {
    @Override
    public void learn() {
        System.out.println("Я учусь. .zZ");
        IntStream.range(0, 1000000).forEach(i -> Math.log(i));
        System.out.println("Я закончил учиться");
    }
}

class StudentWithTimer implements Learner {
    private Learner learner;

    public StudentWithTimer(Learner learner) {
        this.learner = learner;
    }

    @Override
    public void learn() {
        long start = System.currentTimeMillis();
        learner.learn();
        System.out.printf("Время учёбы: %s ms", System.currentTimeMillis() - start);
    }
}

class StudentWithClock implements Learner{
    Learner learner;

    StudentWithClock(Learner learner){
        this.learner = learner;
    }

    @Override
    public void learn(){
        learner.learn();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        System.out.println("Текущее время:" + LocalTime.now().format(formatter));
    }
}

public class Main {
    public static void main(String[] args) {
       Learner learner = new StudentWithClock(new Student());
       learner.learn();
    }
}