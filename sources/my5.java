// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class my5 extends jb1 {
    public final vy5 r;

    public my5(dy2 dy2Var, vy5 vy5Var) {
        super(1, dy2Var);
        this.r = vy5Var;
    }

    @Override // jb1
    public final Throwable p(vy5 vy5Var) {
        Throwable c;
        Object v = this.r.v();
        return (!(v instanceof oy5) || (c = ((oy5) v).c()) == null) ? v instanceof br2 ? ((br2) v).a : vy5Var.getCancellationException() : c;
    }

    @Override // jb1
    public final String y() {
        return "AwaitContinuation";
    }
}
