// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class nx6 {
    public static final mx6 a;
    public static final mx6 b;

    static {
        cd9 cd9Var = cd9.c;
        mx6 mx6Var = null;
        try {
            mx6Var = (mx6) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = mx6Var;
        b = new mx6();
    }
}
