// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class o96 {
    public static final n96 a;
    public static final n96 b;

    static {
        d09 d09Var = d09.c;
        n96 n96Var = null;
        try {
            n96Var = (n96) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = n96Var;
        b = new n96();
    }
}
