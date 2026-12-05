// default package

/* loaded from: classes.dex */
public abstract class ssd {
    public static final jsd a = new jsd();
    public static final jsd b;

    static {
        jsd jsdVar = null;
        try {
            jsdVar = (jsd) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = jsdVar;
    }
}
