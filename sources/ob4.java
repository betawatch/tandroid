// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class ob4 {
    public static final nb4 a = new nb4();
    public static final nb4 b;

    static {
        f59 f59Var = f59.c;
        nb4 nb4Var = null;
        try {
            nb4Var = (nb4) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = nb4Var;
    }
}
