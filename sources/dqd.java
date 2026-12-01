// default package

/* loaded from: classes.dex */
public abstract class dqd {
    public static final upd a = new upd();
    public static final upd b;

    static {
        upd updVar = null;
        try {
            updVar = (upd) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = updVar;
    }
}
