// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class n26 extends mc1 {
    public final w26 r;

    public n26(wy2 wy2Var, w26 w26Var) {
        super(1, wy2Var);
        this.r = w26Var;
    }

    @Override // mc1
    public final Throwable p(w26 w26Var) {
        Throwable c;
        Object v = this.r.v();
        return (!(v instanceof p26) || (c = ((p26) v).c()) == null) ? v instanceof vr2 ? ((vr2) v).a : w26Var.getCancellationException() : c;
    }

    @Override // mc1
    public final String y() {
        return "AwaitContinuation";
    }
}
