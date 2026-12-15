// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class cr6 {
    public static final br6 a;
    public static final br6 b;

    static {
        u59 u59Var = u59.c;
        br6 br6Var = null;
        try {
            br6Var = (br6) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = br6Var;
        b = new br6();
    }
}
