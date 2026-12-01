// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class d94 {
    public static final c94 a = new c94();
    public static final c94 b;

    static {
        h19 h19Var = h19.c;
        c94 c94Var = null;
        try {
            c94Var = (c94) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = c94Var;
    }
}
