// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class p5c extends d5a implements Runnable {
    public final long f;

    public p5c(long j, nz2 nz2Var) {
        super(nz2Var, nz2Var.getContext());
        this.f = j;
    }

    @Override // c2, t26
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        pwe.b(this.d);
        i(new o5c("Timed out waiting for " + this.f + " ms", this));
    }
}
