// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class o94 {
    public static final n94 a = new n94();
    public static final n94 b;

    static {
        q19 q19Var = q19.c;
        n94 n94Var = null;
        try {
            n94Var = (n94) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = n94Var;
    }
}
