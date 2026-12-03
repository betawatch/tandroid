// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class kyb extends sz9 implements Runnable {
    public final long f;

    public kyb(long j, wy2 wy2Var) {
        super(wy2Var, wy2Var.getContext());
        this.f = j;
    }

    @Override // c2, oz5
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        yoe.b(this.d);
        i(new jyb("Timed out waiting for " + this.f + " ms", this));
    }
}
