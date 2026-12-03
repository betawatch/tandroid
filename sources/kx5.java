// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
