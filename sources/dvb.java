// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class dvb extends sw9 implements Runnable {
    public final long f;

    public dvb(long j, ix2 ix2Var) {
        super(ix2Var, ix2Var.getContext());
        this.f = j;
    }

    @Override // c2, tw5
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        xke.b(this.d);
        i(new cvb("Timed out waiting for " + this.f + " ms", this));
    }
}
