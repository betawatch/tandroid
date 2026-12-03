// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
