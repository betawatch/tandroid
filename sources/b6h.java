// default package

/* loaded from: classes.dex */
public abstract class b6h {
    public static final u5h a;
    public static final u5h b;

    static {
        u5h u5hVar = null;
        try {
            u5hVar = (u5h) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = u5hVar;
        b = new u5h();
    }
}
