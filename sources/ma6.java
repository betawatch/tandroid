// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class ma6 {
    public static final la6 a;
    public static final la6 b;

    static {
        g19 g19Var = g19.c;
        la6 la6Var = null;
        try {
            la6Var = (la6) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = la6Var;
        b = new la6();
    }
}
