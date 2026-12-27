// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class fz7 {
    public static final ez7 a;
    public static final ez7 b;

    static {
        cd9 cd9Var = cd9.c;
        ez7 ez7Var = null;
        try {
            ez7Var = (ez7) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = ez7Var;
        b = new ez7();
    }
}
