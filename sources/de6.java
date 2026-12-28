// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class de6 {
    public static final ce6 a;
    public static final ce6 b;

    static {
        f59 f59Var = f59.c;
        ce6 ce6Var = null;
        try {
            ce6Var = (ce6) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = ce6Var;
        b = new ce6();
    }
}
