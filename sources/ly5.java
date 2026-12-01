// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ly5 extends jb1 {
    public final uy5 r;

    public ly5(dy2 dy2Var, uy5 uy5Var) {
        super(1, dy2Var);
        this.r = uy5Var;
    }

    @Override // jb1
    public final Throwable p(uy5 uy5Var) {
        Throwable c;
        Object v = this.r.v();
        return (!(v instanceof ny5) || (c = ((ny5) v).c()) == null) ? v instanceof br2 ? ((br2) v).a : uy5Var.getCancellationException() : c;
    }

    @Override // jb1
    public final String y() {
        return "AwaitContinuation";
    }
}
