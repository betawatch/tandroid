// default package

/* loaded from: classes.dex */
public abstract class d3g {
    public static final w2g a;
    public static final w2g b;

    static {
        w2g w2gVar = null;
        try {
            w2gVar = (w2g) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = w2gVar;
        b = new w2g();
    }
}
