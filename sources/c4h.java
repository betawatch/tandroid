// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class c4h {
    public static final pu9 a(Throwable th) {
        th.getClass();
        return new pu9(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof pu9) {
            throw ((pu9) obj).a;
        }
    }
}
