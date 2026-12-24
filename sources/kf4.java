// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class kf4 {
    public static final jf4 a = new jf4();
    public static final jf4 b;

    static {
        ge9 ge9Var = ge9.c;
        jf4 jf4Var = null;
        try {
            jf4Var = (jf4) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = jf4Var;
    }
}
