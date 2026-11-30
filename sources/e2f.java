// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class e2f {
    public static final xh9 a(Throwable th) {
        th.getClass();
        return new xh9(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof xh9) {
            throw ((xh9) obj).a;
        }
    }
}
