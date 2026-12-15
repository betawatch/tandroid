// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class m9f {
    public static final a9f a;
    public static final a9f b;

    static {
        a9f a9fVar = null;
        try {
            a9fVar = (a9f) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = a9fVar;
        b = new a9f();
    }
}
