// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class if4 {
    public static final hf4 a = new hf4();
    public static final hf4 b;

    static {
        gd9 gd9Var = gd9.c;
        hf4 hf4Var = null;
        try {
            hf4Var = (hf4) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = hf4Var;
    }
}
