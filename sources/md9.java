// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
