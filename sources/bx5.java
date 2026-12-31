// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class bx5 extends bz5 {
    public static final /* synthetic */ long f = jy.a.objectFieldOffset(bx5.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final hu4 e;

    public bx5(hu4 hu4Var) {
        this.e = hu4Var;
    }

    @Override // bz5
    public final boolean k() {
        return true;
    }

    @Override // bz5
    public final void l(Throwable th) {
        if (jy.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
