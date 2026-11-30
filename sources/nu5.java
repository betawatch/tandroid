// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class nu5 extends jw5 {
    public static final /* synthetic */ long f = ex.a.objectFieldOffset(nu5.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final rs4 e;

    public nu5(rs4 rs4Var) {
        this.e = rs4Var;
    }

    @Override // jw5
    public final boolean k() {
        return true;
    }

    @Override // jw5
    public final void l(Throwable th) {
        if (ex.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
