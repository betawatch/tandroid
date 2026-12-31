// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class fd9 {
    public static final gd9 a;

    static {
        gd9 gd9Var = null;
        try {
            gd9Var = (gd9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (gd9Var == null) {
            gd9Var = new gd9();
        }
        a = gd9Var;
    }

    public static ti2 a(Class cls) {
        a.getClass();
        return new ti2(cls);
    }
}
