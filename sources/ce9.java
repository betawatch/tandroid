// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class ce9 {
    public static final de9 a;

    static {
        de9 de9Var = null;
        try {
            de9Var = (de9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (de9Var == null) {
            de9Var = new de9();
        }
        a = de9Var;
    }

    public static zj2 a(Class cls) {
        a.getClass();
        return new zj2(cls);
    }
}
