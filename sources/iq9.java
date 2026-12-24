// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class iq9 {
    public static final jq9 a;

    static {
        jq9 jq9Var = null;
        try {
            jq9Var = (jq9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (jq9Var == null) {
            jq9Var = new jq9();
        }
        a = jq9Var;
    }

    public static an2 a(Class cls) {
        a.getClass();
        return new an2(cls);
    }
}
