// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class i84 {
    public static final h84 a = new h84();
    public static final h84 b;

    static {
        d09 d09Var = d09.c;
        h84 h84Var = null;
        try {
            h84Var = (h84) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = h84Var;
    }
}
