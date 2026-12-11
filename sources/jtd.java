// default package

/* loaded from: classes.dex */
public abstract class jtd {
    public static final atd a = new atd();
    public static final atd b;

    static {
        atd atdVar = null;
        try {
            atdVar = (atd) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = atdVar;
    }
}
