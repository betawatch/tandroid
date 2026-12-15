// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class ds7 {
    public static final cs7 a;
    public static final cs7 b;

    static {
        q59 q59Var = q59.c;
        cs7 cs7Var = null;
        try {
            cs7Var = (cs7) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = cs7Var;
        b = new cs7();
    }
}
