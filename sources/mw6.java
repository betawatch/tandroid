// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class mw6 {
    public static final lw6 a;
    public static final lw6 b;

    static {
        oc9 oc9Var = oc9.c;
        lw6 lw6Var = null;
        try {
            lw6Var = (lw6) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = lw6Var;
        b = new lw6();
    }
}
