// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class io6 {
    public static final ho6 a;
    public static final ho6 b;

    static {
        y19 y19Var = y19.c;
        ho6 ho6Var = null;
        try {
            ho6Var = (ho6) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = ho6Var;
        b = new ho6();
    }
}
