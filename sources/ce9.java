// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class ce9 {
    public static final de9 a;

    static {
        de9 de9Var = null;
        try {
            de9Var = (de9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (de9Var == null) {
            de9Var = new de9();
        }
        a = de9Var;
    }

    public static ak2 a(Class cls) {
        a.getClass();
        return new ak2(cls);
    }
}
