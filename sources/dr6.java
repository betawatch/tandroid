// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class dr6 {
    public static final cr6 a;
    public static final cr6 b;

    static {
        f59 f59Var = f59.c;
        cr6 cr6Var = null;
        try {
            cr6Var = (cr6) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = cr6Var;
        b = new cr6();
    }
}
