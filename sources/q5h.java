// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class q5h {
    public static final ov9 a(Throwable th) {
        th.getClass();
        return new ov9(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof ov9) {
            throw ((ov9) obj).a;
        }
    }
}
