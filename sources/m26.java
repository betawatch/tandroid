// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class m26 extends lc1 {
    public final v26 r;

    public m26(uy2 uy2Var, v26 v26Var) {
        super(1, uy2Var);
        this.r = v26Var;
    }

    @Override // lc1
    public final Throwable p(v26 v26Var) {
        Throwable c;
        Object v = this.r.v();
        return (!(v instanceof o26) || (c = ((o26) v).c()) == null) ? v instanceof ur2 ? ((ur2) v).a : v26Var.getCancellationException() : c;
    }

    @Override // lc1
    public final String y() {
        return "AwaitContinuation";
    }
}
