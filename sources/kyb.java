// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
