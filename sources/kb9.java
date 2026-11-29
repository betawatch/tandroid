// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class kb9 {
    public static final lb9 a;

    static {
        lb9 lb9Var = null;
        try {
            lb9Var = (lb9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (lb9Var == null) {
            lb9Var = new lb9();
        }
        a = lb9Var;
    }

    public static rj2 a(Class cls) {
        a.getClass();
        return new rj2(cls);
    }
}
