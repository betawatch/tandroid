// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class cz5 extends xb1 {
    public final lz5 r;

    public cz5(hx2 hx2Var, lz5 lz5Var) {
        super(1, hx2Var);
        this.r = lz5Var;
    }

    @Override // xb1
    public final Throwable p(lz5 lz5Var) {
        Throwable c;
        Object v = this.r.v();
        return (!(v instanceof ez5) || (c = ((ez5) v).c()) == null) ? v instanceof fq2 ? ((fq2) v).a : lz5Var.getCancellationException() : c;
    }

    @Override // xb1
    public final String y() {
        return "AwaitContinuation";
    }
}
