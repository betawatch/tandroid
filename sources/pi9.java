// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class pi9 {
    public static final qi9 a;

    static {
        qi9 qi9Var = null;
        try {
            qi9Var = (qi9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (qi9Var == null) {
            qi9Var = new qi9();
        }
        a = qi9Var;
    }

    public static fk2 a(Class cls) {
        a.getClass();
        return new fk2(cls);
    }
}
