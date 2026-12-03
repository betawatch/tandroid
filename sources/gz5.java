// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class gz5 extends vb1 {
    public final pz5 r;

    public gz5(wy2 wy2Var, pz5 pz5Var) {
        super(1, wy2Var);
        this.r = pz5Var;
    }

    @Override // vb1
    public final Throwable p(pz5 pz5Var) {
        Throwable c;
        Object v = this.r.v();
        return (!(v instanceof iz5) || (c = ((iz5) v).c()) == null) ? v instanceof or2 ? ((or2) v).a : pz5Var.getCancellationException() : c;
    }

    @Override // vb1
    public final String y() {
        return "AwaitContinuation";
    }
}
