// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class d4f {
    public static final r3f a;
    public static final r3f b;

    static {
        r3f r3fVar = null;
        try {
            r3fVar = (r3f) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = r3fVar;
        b = new r3f();
    }
}
