// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class j4f {
    public static final qj9 a(Throwable th) {
        th.getClass();
        return new qj9(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof qj9) {
            throw ((qj9) obj).a;
        }
    }
}
