// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
