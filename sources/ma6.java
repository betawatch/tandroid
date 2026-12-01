// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class ma6 {
    public static final la6 a;
    public static final la6 b;

    static {
        h19 h19Var = h19.c;
        la6 la6Var = null;
        try {
            la6Var = (la6) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = la6Var;
        b = new la6();
    }
}
