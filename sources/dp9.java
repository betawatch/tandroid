// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class dp9 {
    public static final ep9 a;

    static {
        ep9 ep9Var = null;
        try {
            ep9Var = (ep9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (ep9Var == null) {
            ep9Var = new ep9();
        }
        a = ep9Var;
    }

    public static rm2 a(Class cls) {
        a.getClass();
        return new rm2(cls);
    }
}
