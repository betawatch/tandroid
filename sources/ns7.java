// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class ns7 {
    public static final ms7 a;
    public static final ms7 b;

    static {
        f59 f59Var = f59.c;
        ms7 ms7Var = null;
        try {
            ms7Var = (ms7) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = ms7Var;
        b = new ms7();
    }
}
