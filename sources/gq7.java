// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class gq7 {
    public static final fq7 a;
    public static final fq7 b;

    static {
        f39 f39Var = f39.c;
        fq7 fq7Var = null;
        try {
            fq7Var = (fq7) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = fq7Var;
        b = new fq7();
    }
}
