// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class i6f {
    public static final il9 a(Throwable th) {
        th.getClass();
        return new il9(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof il9) {
            throw ((il9) obj).a;
        }
    }
}
