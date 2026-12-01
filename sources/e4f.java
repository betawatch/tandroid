// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
