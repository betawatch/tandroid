// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class ho6 {
    public static final go6 a;
    public static final go6 b;

    static {
        x19 x19Var = x19.c;
        go6 go6Var = null;
        try {
            go6Var = (go6) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = go6Var;
        b = new go6();
    }
}
