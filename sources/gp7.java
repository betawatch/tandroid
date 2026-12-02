// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class gp7 {
    public static final fp7 a;
    public static final fp7 b;

    static {
        h19 h19Var = h19.c;
        fp7 fp7Var = null;
        try {
            fp7Var = (fp7) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = fp7Var;
        b = new fp7();
    }
}
