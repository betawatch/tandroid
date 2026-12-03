// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class jo6 {
    public static final io6 a;
    public static final io6 b;

    static {
        y19 y19Var = y19.c;
        io6 io6Var = null;
        try {
            io6Var = (io6) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = io6Var;
        b = new io6();
    }
}
