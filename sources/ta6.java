// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class ta6 {
    public static final sa6 a;
    public static final sa6 b;

    static {
        q19 q19Var = q19.c;
        sa6 sa6Var = null;
        try {
            sa6Var = (sa6) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = sa6Var;
        b = new sa6();
    }
}
