// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class mg9 {
    public static final ng9 a;

    static {
        ng9 ng9Var = null;
        try {
            ng9Var = (ng9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (ng9Var == null) {
            ng9Var = new ng9();
        }
        a = ng9Var;
    }

    public static ik2 a(Class cls) {
        a.getClass();
        return new ik2(cls);
    }
}
