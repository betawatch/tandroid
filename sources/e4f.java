// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
