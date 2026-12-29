// default package

/* loaded from: classes.dex */
public abstract class tlg {
    public static final jlg a = new jlg();
    public static final jlg b;

    static {
        jlg jlgVar = null;
        try {
            jlgVar = (jlg) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = jlgVar;
    }
}
