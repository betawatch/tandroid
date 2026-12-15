// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class q8f {
    public static final xm9 a(Throwable th) {
        th.getClass();
        return new xm9(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof xm9) {
            throw ((xm9) obj).a;
        }
    }
}
