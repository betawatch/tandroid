// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class u1f {
    public static final i1f a;
    public static final i1f b;

    static {
        i1f i1fVar = null;
        try {
            i1fVar = (i1f) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = i1fVar;
        b = new i1f();
    }
}
