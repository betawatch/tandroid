// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
