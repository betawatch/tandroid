// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class hb6 {
    public static final gb6 a;
    public static final gb6 b;

    static {
        y19 y19Var = y19.c;
        gb6 gb6Var = null;
        try {
            gb6Var = (gb6) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = gb6Var;
        b = new gb6();
    }
}
