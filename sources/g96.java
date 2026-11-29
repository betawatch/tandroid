// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class g96 {
    public static final f96 a;
    public static final f96 b;

    static {
        dz8 dz8Var = dz8.c;
        f96 f96Var = null;
        try {
            f96Var = (f96) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = f96Var;
        b = new f96();
    }
}
