// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class kw5 extends xa1 {
    public final tw5 r;

    public kw5(ix2 ix2Var, tw5 tw5Var) {
        super(1, ix2Var);
        this.r = tw5Var;
    }

    @Override // xa1
    public final Throwable p(tw5 tw5Var) {
        Throwable c;
        Object v = this.r.v();
        return (!(v instanceof mw5) || (c = ((mw5) v).c()) == null) ? v instanceof hq2 ? ((hq2) v).a : tw5Var.getCancellationException() : c;
    }

    @Override // xa1
    public final String y() {
        return "AwaitContinuation";
    }
}
