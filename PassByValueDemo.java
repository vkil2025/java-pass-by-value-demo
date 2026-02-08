/**
 * PassByValueDemo.java
 *
 * Demonstrates Java parameter passing behavior:
 * - Primitives are passed by value (the value is copied).
 * - Object references are passed by value (the reference value is copied).
 *
 * Compile:
 *   javac PassByValueDemo.java
 *
 * Run:
 *   java PassByValueDemo
 */
public class PassByValueDemo {

    static class Person {
        String name;

        Person(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return "Person{name='" + name + "'}";
        }
    }

    // 1) Primitive example: int is passed by value
    static void changePrimitive(int x) {
        x = 99; // changes only the local copy
    }

    // 2) Object mutation example: reference is passed by value, but object can be mutated
    static void mutateObject(Person p) {
        p.name = "Changed Inside Method"; // mutates same object
    }

    // 3) Object reassignment example: reassigning parameter does NOT affect caller variable
    static void reassignObject(Person p) {
        p = new Person("New Person Inside Method"); // only changes local copy of the reference
    }

    // 4) Swap attempt: does not swap the caller's variables
    static void swapPeople(Person a, Person b) {
        Person temp = a;
        a = b;
        b = temp;
    }

    public static void main(String[] args) {
        int n = 10;
        System.out.println("Before changePrimitive: n = " + n);
        changePrimitive(n);
        System.out.println("After  changePrimitive: n = " + n);
        System.out.println();

        Person person = new Person("Original Name");
        System.out.println("Before mutateObject:   person = " + person);
        mutateObject(person);
        System.out.println("After  mutateObject:   person = " + person);
        System.out.println();

        System.out.println("Before reassignObject: person = " + person);
        reassignObject(person);
        System.out.println("After  reassignObject: person = " + person);
        System.out.println();

        Person p1 = new Person("Alice");
        Person p2 = new Person("Bob");
        System.out.println("Before swapPeople:     p1 = " + p1 + ", p2 = " + p2);
        swapPeople(p1, p2);
        System.out.println("After  swapPeople:     p1 = " + p1 + ", p2 = " + p2);
    }
}
