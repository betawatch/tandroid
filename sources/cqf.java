// default package

/* loaded from: classes.dex */
public abstract class cqf {
    public static final spf a = new spf();
    public static final spf b;

    static {
        spf spfVar = null;
        try {
            spfVar = (spf) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = spfVar;
    }
}
