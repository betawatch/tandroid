// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class fq6 {
    public static final eq6 a;
    public static final eq6 b;

    static {
        o49 o49Var = o49.c;
        eq6 eq6Var = null;
        try {
            eq6Var = (eq6) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = eq6Var;
        b = new eq6();
    }
}
