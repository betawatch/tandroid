// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class rf9 {
    public static final sf9 a;

    static {
        sf9 sf9Var = null;
        try {
            sf9Var = (sf9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (sf9Var == null) {
            sf9Var = new sf9();
        }
        a = sf9Var;
    }

    public static ek2 a(Class cls) {
        a.getClass();
        return new ek2(cls);
    }
}
