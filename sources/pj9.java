// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class pj9 {
    public static final qj9 a;

    static {
        qj9 qj9Var = null;
        try {
            qj9Var = (qj9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (qj9Var == null) {
            qj9Var = new qj9();
        }
        a = qj9Var;
    }

    public static uk2 a(Class cls) {
        a.getClass();
        return new uk2(cls);
    }
}
