// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class fz5 extends vb1 {
    public final oz5 r;

    public fz5(wy2 wy2Var, oz5 oz5Var) {
        super(1, wy2Var);
        this.r = oz5Var;
    }

    @Override // vb1
    public final Throwable p(oz5 oz5Var) {
        Throwable c;
        Object v = this.r.v();
        return (!(v instanceof hz5) || (c = ((hz5) v).c()) == null) ? v instanceof or2 ? ((or2) v).a : oz5Var.getCancellationException() : c;
    }

    @Override // vb1
    public final String y() {
        return "AwaitContinuation";
    }
}
