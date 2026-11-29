// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class im6 {
    public static final hm6 a;
    public static final hm6 b;

    static {
        dz8 dz8Var = dz8.c;
        hm6 hm6Var = null;
        try {
            hm6Var = (hm6) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = hm6Var;
        b = new hm6();
    }
}
