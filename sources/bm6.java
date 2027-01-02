// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class bm6 {
    public static final am6 a;
    public static final am6 b;

    static {
        hy8 hy8Var = hy8.c;
        am6 am6Var = null;
        try {
            am6Var = (am6) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = am6Var;
        b = new am6();
    }
}
