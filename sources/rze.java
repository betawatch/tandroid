// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class rze extends ky9 implements Runnable {
    public final long f;

    public rze(long j, hx2 hx2Var) {
        super(hx2Var, hx2Var.getContext());
        this.f = j;
    }

    @Override // b2, lz5
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        cth.b(this.d);
        i(new qze("Timed out waiting for " + this.f + " ms", this));
    }
}
