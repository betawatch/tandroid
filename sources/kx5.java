// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class kx5 extends gz5 {
    public static final /* synthetic */ long f = rx.a.objectFieldOffset(kx5.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final nu4 e;

    public kx5(nu4 nu4Var) {
        this.e = nu4Var;
    }

    @Override // gz5
    public final boolean k() {
        return true;
    }

    @Override // gz5
    public final void l(Throwable th) {
        if (rx.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
