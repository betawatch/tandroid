// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class mwe {
    public static final dwe a = new dwe();
    public static final dwe b;

    static {
        dwe dweVar = null;
        try {
            dweVar = (dwe) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = dweVar;
    }
}
