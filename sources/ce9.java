// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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

    public static ak2 a(Class cls) {
        a.getClass();
        return new ak2(cls);
    }
}
