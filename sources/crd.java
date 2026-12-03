// default package

/* loaded from: classes.dex */
public abstract class crd {
    public static final tqd a = new tqd();
    public static final tqd b;

    static {
        tqd tqdVar = null;
        try {
            tqdVar = (tqd) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = tqdVar;
    }
}
