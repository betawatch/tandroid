// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class jz7 {
    public static final iz7 a;
    public static final iz7 b;

    static {
        gd9 gd9Var = gd9.c;
        iz7 iz7Var = null;
        try {
            iz7Var = (iz7) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = iz7Var;
        b = new iz7();
    }
}
