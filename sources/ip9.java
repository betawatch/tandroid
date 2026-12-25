// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class ip9 {
    public static final jp9 a;

    static {
        jp9 jp9Var = null;
        try {
            jp9Var = (jp9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (jp9Var == null) {
            jp9Var = new jp9();
        }
        a = jp9Var;
    }

    public static ym2 a(Class cls) {
        a.getClass();
        return new ym2(cls);
    }
}
