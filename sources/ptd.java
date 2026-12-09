// default package

/* loaded from: classes.dex */
public abstract class ptd {
    public static final gtd a = new gtd();
    public static final gtd b;

    static {
        gtd gtdVar = null;
        try {
            gtdVar = (gtd) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = gtdVar;
    }
}
