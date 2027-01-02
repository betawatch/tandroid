// default package

/* loaded from: classes.dex */
public abstract class j3h {
    public static final d3h a;
    public static final d3h b;

    static {
        d3h d3hVar = null;
        try {
            d3hVar = (d3h) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = d3hVar;
        b = new d3h();
    }
}
