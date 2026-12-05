// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class rb6 {
    public static final qb6 a;
    public static final qb6 b;

    static {
        f39 f39Var = f39.c;
        qb6 qb6Var = null;
        try {
            qb6Var = (qb6) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = qb6Var;
        b = new qb6();
    }
}
