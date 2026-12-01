// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qxb extends cz9 implements Runnable {
    public final long f;

    public qxb(long j, dy2 dy2Var) {
        super(dy2Var, dy2Var.getContext());
        this.f = j;
    }

    @Override // c2, vy5
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        zne.b(this.d);
        i(new pxb("Timed out waiting for " + this.f + " ms", this));
    }
}
