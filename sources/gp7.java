// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class gp7 {
    public static final fp7 a;
    public static final fp7 b;

    static {
        g19 g19Var = g19.c;
        fp7 fp7Var = null;
        try {
            fp7Var = (fp7) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = fp7Var;
        b = new fp7();
    }
}
