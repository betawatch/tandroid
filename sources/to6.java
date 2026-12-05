// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class to6 {
    public static final so6 a;
    public static final so6 b;

    static {
        f39 f39Var = f39.c;
        so6 so6Var = null;
        try {
            so6Var = (so6) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = so6Var;
        b = new so6();
    }
}
