// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class b3f {
    public static final p2f a;
    public static final p2f b;

    static {
        p2f p2fVar = null;
        try {
            p2fVar = (p2f) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = p2fVar;
        b = new p2f();
    }
}
