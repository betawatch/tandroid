// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class ta4 {
    public static final sa4 a = new sa4();
    public static final sa4 b;

    static {
        q79 q79Var = q79.c;
        sa4 sa4Var = null;
        try {
            sa4Var = (sa4) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = sa4Var;
    }
}
