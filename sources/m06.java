// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class m06 extends l26 {
    public static final /* synthetic */ long f = ny.a.objectFieldOffset(m06.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final ww4 e;

    public m06(ww4 ww4Var) {
        this.e = ww4Var;
    }

    @Override // l26
    public final boolean k() {
        return true;
    }

    @Override // l26
    public final void l(Throwable th) {
        if (ny.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
