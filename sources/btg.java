// default package

/* loaded from: classes.dex */
public abstract class btg {
    public static final rsg a = new rsg();
    public static final rsg b;

    static {
        rsg rsgVar = null;
        try {
            rsgVar = (rsg) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = rsgVar;
    }
}
