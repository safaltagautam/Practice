public class animal1 {
    String name;
    public void eating(){
        System.out.println("Name"+ name);
    }
}
class Dog extends animal1{
    public void bark(){
        System.out.println(name+"barking:");
    }
}
class cat extends animal1{
    public void meow(){
        System.out.println(name+"meowing:");
    }
}
class puppy extends Dog{
    public void play(){
        System.out.println(name+"playing:");
    }
}
class MainAnimal1Call{
    public static void main(String[] args) {
        Dog d1 = new Dog();
        d1.name="Ramu";
        d1.eating();
        d1.bark();
        cat c1 = new cat();
        c1.name="Billu";
        c1.eating();
        c1.meow();
        puppy p1 = new puppy();
        p1.name="Kuku";
        p1.eating();
        p1.bark();
    }
}








// public class animal1 {

//     String name;

//     public void eating() {
//         System.out.println("Name\n" + name);

//     }

// }

// class bhandari extends animal1 {
//     public void bark() {
//         System.out.println(name + "\tBhow Bhow");
//     }

// }

// class ramu extends bhandari {

// }

// class rajiv extends animal1 {
//     public void meow() {
//         System.out.println(name + "meooooooow");
//     }

// }

// class mainJanwar {
//     public static void main(String[] args) {
//         bhandari d1 = new bhandari();
//         rajiv c1 = new rajiv();
//         ramu r1 = new ramu();
//         r1.name = "bhando";
//         r1.eating();
//         r1.bark();
//         d1.name = "bhand";
//         d1.eating();
//         c1.name = "raaaw";
//         c1.eating();
//     }
// }

