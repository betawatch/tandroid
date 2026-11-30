// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class k0f {
    public static final qg9 a(Throwable th) {
        th.getClass();
        return new qg9(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof qg9) {
            throw ((qg9) obj).a;
        }
    }
}
