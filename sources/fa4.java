// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class fa4 {
    public static final ea4 a = new ea4();
    public static final ea4 b;

    static {
        o49 o49Var = o49.c;
        ea4 ea4Var = null;
        try {
            ea4Var = (ea4) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = ea4Var;
    }
}
