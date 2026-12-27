// default package

/* loaded from: classes.dex */
public abstract class rrf {
    public static final hrf a = new hrf();
    public static final hrf b;

    static {
        hrf hrfVar = null;
        try {
            hrfVar = (hrf) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = hrfVar;
    }
}
