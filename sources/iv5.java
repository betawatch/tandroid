// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class iv5 extends ex5 {
    public static final /* synthetic */ long f = fy.a.objectFieldOffset(iv5.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final ws4 e;

    public iv5(ws4 ws4Var) {
        this.e = ws4Var;
    }

    @Override // ex5
    public final boolean k() {
        return true;
    }

    @Override // ex5
    public final void l(Throwable th) {
        if (fy.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
