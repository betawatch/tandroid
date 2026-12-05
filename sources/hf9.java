// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class hf9 {
    public static final if9 a;

    static {
        if9 if9Var = null;
        try {
            if9Var = (if9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (if9Var == null) {
            if9Var = new if9();
        }
        a = if9Var;
    }

    public static zj2 a(Class cls) {
        a.getClass();
        return new zj2(cls);
    }
}
