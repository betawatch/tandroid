// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
