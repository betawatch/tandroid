// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class kyb extends tz9 implements Runnable {
    public final long f;

    public kyb(long j, xy2 xy2Var) {
        super(xy2Var, xy2Var.getContext());
        this.f = j;
    }

    @Override // c2, qz5
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        yoe.b(this.d);
        i(new jyb("Timed out waiting for " + this.f + " ms", this));
    }
}
