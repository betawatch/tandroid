// default package

/* loaded from: classes.dex */
public abstract class itg {
    public static final ysg a = new ysg();
    public static final ysg b;

    static {
        ysg ysgVar = null;
        try {
            ysgVar = (ysg) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = ysgVar;
    }
}
