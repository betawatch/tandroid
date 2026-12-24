// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
