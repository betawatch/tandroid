// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class j4f {
    public static final rj9 a(Throwable th) {
        th.getClass();
        return new rj9(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof rj9) {
            throw ((rj9) obj).a;
        }
    }
}
