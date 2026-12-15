// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class er6 {
    public static final dr6 a;
    public static final dr6 b;

    static {
        w59 w59Var = w59.c;
        dr6 dr6Var = null;
        try {
            dr6Var = (dr6) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = dr6Var;
        b = new dr6();
    }
}
