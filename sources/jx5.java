// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class jx5 extends fz5 {
    public static final /* synthetic */ long f = qx.a.objectFieldOffset(jx5.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final mu4 e;

    public jx5(mu4 mu4Var) {
        this.e = mu4Var;
    }

    @Override // fz5
    public final boolean k() {
        return true;
    }

    @Override // fz5
    public final void l(Throwable th) {
        if (qx.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
