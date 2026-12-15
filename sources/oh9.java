// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class oh9 {
    public static final ph9 a;

    static {
        ph9 ph9Var = null;
        try {
            ph9Var = (ph9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (ph9Var == null) {
            ph9Var = new ph9();
        }
        a = ph9Var;
    }

    public static uk2 a(Class cls) {
        a.getClass();
        return new uk2(cls);
    }
}
