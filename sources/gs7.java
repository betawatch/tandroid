// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class gs7 {
    public static final fs7 a;
    public static final fs7 b;

    static {
        t59 t59Var = t59.c;
        fs7 fs7Var = null;
        try {
            fs7Var = (fs7) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = fs7Var;
        b = new fs7();
    }
}
