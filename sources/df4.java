// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class df4 {
    public static final cf4 a = new cf4();
    public static final cf4 b;

    static {
        ce9 ce9Var = ce9.c;
        cf4 cf4Var = null;
        try {
            cf4Var = (cf4) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = cf4Var;
    }
}
