// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class b1c extends g2a implements Runnable {
    public final long f;

    public b1c(long j, gz2 gz2Var) {
        super(gz2Var, gz2Var.getContext());
        this.f = j;
    }

    @Override // c2, j16
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        mre.b(this.d);
        i(new a1c("Timed out waiting for " + this.f + " ms", this));
    }
}
