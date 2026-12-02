// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class d94 {
    public static final c94 a = new c94();
    public static final c94 b;

    static {
        h19 h19Var = h19.c;
        c94 c94Var = null;
        try {
            c94Var = (c94) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = c94Var;
    }
}
