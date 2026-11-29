// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class a94 {
    public static final z84 a = new z84();
    public static final z84 b;

    static {
        dz8 dz8Var = dz8.c;
        z84 z84Var = null;
        try {
            z84Var = (z84) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = z84Var;
    }
}
