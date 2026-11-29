// default package

/* loaded from: classes.dex */
public abstract class tnd {
    public static final jnd a = new jnd();
    public static final jnd b;

    static {
        jnd jndVar = null;
        try {
            jndVar = (jnd) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = jndVar;
    }
}
