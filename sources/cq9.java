// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class cq9 {
    public static final dq9 a;

    static {
        dq9 dq9Var = null;
        try {
            dq9Var = (dq9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (dq9Var == null) {
            dq9Var = new dq9();
        }
        a = dq9Var;
    }

    public static sm2 a(Class cls) {
        a.getClass();
        return new sm2(cls);
    }
}
