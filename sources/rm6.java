// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class rm6 {
    public static final qm6 a;
    public static final qm6 b;

    static {
        d09 d09Var = d09.c;
        qm6 qm6Var = null;
        try {
            qm6Var = (qm6) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = qm6Var;
        b = new qm6();
    }
}
