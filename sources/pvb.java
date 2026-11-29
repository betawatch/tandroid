// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pvb extends cx9 implements Runnable {
    public final long f;

    public pvb(long j, fy2 fy2Var) {
        super(fy2Var, fy2Var.getContext());
        this.f = j;
    }

    @Override // c2, ox5
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        mle.b(this.d);
        i(new ovb("Timed out waiting for " + this.f + " ms", this));
    }
}
