// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
