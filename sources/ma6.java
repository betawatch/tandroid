// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class ma6 {
    public static final la6 a;
    public static final la6 b;

    static {
        h19 h19Var = h19.c;
        la6 la6Var = null;
        try {
            la6Var = (la6) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = la6Var;
        b = new la6();
    }
}
