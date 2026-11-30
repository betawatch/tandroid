// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class hc9 {
    public static final ic9 a;

    static {
        ic9 ic9Var = null;
        try {
            ic9Var = (ic9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (ic9Var == null) {
            ic9Var = new ic9();
        }
        a = ic9Var;
    }

    public static ti2 a(Class cls) {
        a.getClass();
        return new ti2(cls);
    }
}
