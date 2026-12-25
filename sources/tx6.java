// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class tx6 {
    public static final sx6 a;
    public static final sx6 b;

    static {
        gd9 gd9Var = gd9.c;
        sx6 sx6Var = null;
        try {
            sx6Var = (sx6) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = sx6Var;
        b = new sx6();
    }
}
