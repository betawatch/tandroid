// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class uh9 {
    public static final vh9 a;

    static {
        vh9 vh9Var = null;
        try {
            vh9Var = (vh9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (vh9Var == null) {
            vh9Var = new vh9();
        }
        a = vh9Var;
    }

    public static uk2 a(Class cls) {
        a.getClass();
        return new uk2(cls);
    }
}
