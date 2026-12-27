// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class cf4 {
    public static final bf4 a = new bf4();
    public static final bf4 b;

    static {
        cd9 cd9Var = cd9.c;
        bf4 bf4Var = null;
        try {
            bf4Var = (bf4) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = bf4Var;
    }
}
