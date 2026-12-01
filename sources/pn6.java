// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class pn6 {
    public static final on6 a;
    public static final on6 b;

    static {
        g19 g19Var = g19.c;
        on6 on6Var = null;
        try {
            on6Var = (on6) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = on6Var;
        b = new on6();
    }
}
