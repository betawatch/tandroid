// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class ge4 {
    public static final fe4 a = new fe4();
    public static final fe4 b;

    static {
        oc9 oc9Var = oc9.c;
        fe4 fe4Var = null;
        try {
            fe4Var = (fe4) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = fe4Var;
    }
}
