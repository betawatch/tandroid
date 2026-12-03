// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ix5 extends ez5 {
    public static final /* synthetic */ long f = qx.a.objectFieldOffset(ix5.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final lu4 e;

    public ix5(lu4 lu4Var) {
        this.e = lu4Var;
    }

    @Override // ez5
    public final boolean k() {
        return true;
    }

    @Override // ez5
    public final void l(Throwable th) {
        if (qx.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
