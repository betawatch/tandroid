// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class r8f {
    public static final v8f a;
    public static final v8f b;

    static {
        v8f v8fVar = null;
        try {
            v8fVar = (v8f) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = v8fVar;
        b = new v8f();
    }
}
