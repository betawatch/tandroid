// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class ta4 {
    public static final sa4 a = new sa4();
    public static final sa4 b;

    static {
        q59 q59Var = q59.c;
        sa4 sa4Var = null;
        try {
            sa4Var = (sa4) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = sa4Var;
    }
}
