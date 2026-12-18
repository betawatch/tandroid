// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class po9 {
    public static final qo9 a;

    static {
        qo9 qo9Var = null;
        try {
            qo9Var = (qo9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (qo9Var == null) {
            qo9Var = new qo9();
        }
        a = qo9Var;
    }

    public static xl2 a(Class cls) {
        a.getClass();
        return new xl2(cls);
    }
}
