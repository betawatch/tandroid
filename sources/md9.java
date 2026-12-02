// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class md9 {
    public static final nd9 a;

    static {
        nd9 nd9Var = null;
        try {
            nd9Var = (nd9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (nd9Var == null) {
            nd9Var = new nd9();
        }
        a = nd9Var;
    }

    public static mj2 a(Class cls) {
        a.getClass();
        return new mj2(cls);
    }
}
