// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class e94 {
    public static final d94 a = new d94();
    public static final d94 b;

    static {
        g19 g19Var = g19.c;
        d94 d94Var = null;
        try {
            d94Var = (d94) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = d94Var;
    }
}
