// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class fx5 extends xb1 {
    public final ox5 r;

    public fx5(fy2 fy2Var, ox5 ox5Var) {
        super(1, fy2Var);
        this.r = ox5Var;
    }

    @Override // xb1
    public final Throwable p(ox5 ox5Var) {
        Throwable c;
        Object v = this.r.v();
        return (!(v instanceof hx5) || (c = ((hx5) v).c()) == null) ? v instanceof er2 ? ((er2) v).a : ox5Var.getCancellationException() : c;
    }

    @Override // xb1
    public final String y() {
        return "AwaitContinuation";
    }
}
