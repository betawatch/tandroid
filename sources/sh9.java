// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class sh9 {
    public static final th9 a;

    static {
        th9 th9Var = null;
        try {
            th9Var = (th9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (th9Var == null) {
            th9Var = new th9();
        }
        a = th9Var;
    }

    public static uk2 a(Class cls) {
        a.getClass();
        return new uk2(cls);
    }
}
