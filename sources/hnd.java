// default package

/* loaded from: classes.dex */
public abstract class hnd {
    public static final xmd a = new xmd();
    public static final xmd b;

    static {
        xmd xmdVar = null;
        try {
            xmdVar = (xmd) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = xmdVar;
    }
}
