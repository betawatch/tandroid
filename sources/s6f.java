// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class s6f {
    public static final g6f a;
    public static final g6f b;

    static {
        g6f g6fVar = null;
        try {
            g6fVar = (g6f) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = g6fVar;
        b = new g6f();
    }
}
