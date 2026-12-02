// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class sxb extends dz9 implements Runnable {
    public final long f;

    public sxb(long j, dy2 dy2Var) {
        super(dy2Var, dy2Var.getContext());
        this.f = j;
    }

    @Override // c2, uy5
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        aoe.b(this.d);
        i(new rxb("Timed out waiting for " + this.f + " ms", this));
    }
}
