// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class tz7 {
    public static final sz7 a;
    public static final sz7 b;

    static {
        ce9 ce9Var = ce9.c;
        sz7 sz7Var = null;
        try {
            sz7Var = (sz7) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = sz7Var;
        b = new sz7();
    }
}
