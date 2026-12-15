// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class br6 {
    public static final ar6 a;
    public static final ar6 b;

    static {
        t59 t59Var = t59.c;
        ar6 ar6Var = null;
        try {
            ar6Var = (ar6) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = ar6Var;
        b = new ar6();
    }
}
