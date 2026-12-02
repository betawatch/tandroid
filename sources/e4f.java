// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class e4f {
    public static final s3f a;
    public static final s3f b;

    static {
        s3f s3fVar = null;
        try {
            s3fVar = (s3f) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = s3fVar;
        b = new s3f();
    }
}
