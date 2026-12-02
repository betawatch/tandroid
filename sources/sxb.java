// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
