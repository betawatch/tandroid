// default package

/* loaded from: classes.dex */
public abstract class avd {
    public static final rud a = new rud();
    public static final rud b;

    static {
        rud rudVar = null;
        try {
            rudVar = (rud) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = rudVar;
    }
}
