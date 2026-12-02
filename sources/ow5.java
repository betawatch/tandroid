// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ow5 extends ky5 {
    public static final /* synthetic */ long f = dx.a.objectFieldOffset(ow5.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile = 0;
    public final st4 e;

    public ow5(st4 st4Var) {
        this.e = st4Var;
    }

    @Override // ky5
    public final boolean k() {
        return true;
    }

    @Override // ky5
    public final void l(Throwable th) {
        if (dx.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
