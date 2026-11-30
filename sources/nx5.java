// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class nx5 extends xa1 {
    public final wx5 r;

    public nx5(kx2 kx2Var, wx5 wx5Var) {
        super(1, kx2Var);
        this.r = wx5Var;
    }

    @Override // xa1
    public final Throwable p(wx5 wx5Var) {
        Throwable c;
        Object v = this.r.v();
        return (!(v instanceof px5) || (c = ((px5) v).c()) == null) ? v instanceof iq2 ? ((iq2) v).a : wx5Var.getCancellationException() : c;
    }

    @Override // xa1
    public final String y() {
        return "AwaitContinuation";
    }
}
