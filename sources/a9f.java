// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class a9f {
    public static final an9 a(Throwable th) {
        th.getClass();
        return new an9(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof an9) {
            throw ((an9) obj).a;
        }
    }
}
