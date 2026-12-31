// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class mp7 {
    public static final lp7 a;
    public static final lp7 b;

    static {
        q19 q19Var = q19.c;
        lp7 lp7Var = null;
        try {
            lp7Var = (lp7) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = lp7Var;
        b = new lp7();
    }
}
