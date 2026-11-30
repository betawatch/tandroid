// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qv5 extends mx5 {
    public static final /* synthetic */ long f = ex.a.objectFieldOffset(qv5.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final ws4 e;

    public qv5(ws4 ws4Var) {
        this.e = ws4Var;
    }

    @Override // mx5
    public final boolean k() {
        return true;
    }

    @Override // mx5
    public final void l(Throwable th) {
        if (ex.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
