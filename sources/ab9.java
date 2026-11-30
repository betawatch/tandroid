// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class ab9 {
    public static final bb9 a;

    static {
        bb9 bb9Var = null;
        try {
            bb9Var = (bb9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (bb9Var == null) {
            bb9Var = new bb9();
        }
        a = bb9Var;
    }

    public static si2 a(Class cls) {
        a.getClass();
        return new si2(cls);
    }
}
