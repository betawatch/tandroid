// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
