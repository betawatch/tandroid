// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class m99 {
    public static final n99 a;

    static {
        n99 n99Var = null;
        try {
            n99Var = (n99) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (n99Var == null) {
            n99Var = new n99();
        }
        a = n99Var;
    }

    public static xh2 a(Class cls) {
        a.getClass();
        return new xh2(cls);
    }
}
