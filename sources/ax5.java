// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ax5 extends rb1 {
    public final jx5 r;

    public ax5(iw2 iw2Var, jx5 jx5Var) {
        super(1, iw2Var);
        this.r = jx5Var;
    }

    @Override // rb1
    public final Throwable p(jx5 jx5Var) {
        Throwable c;
        Object v = this.r.v();
        return (!(v instanceof cx5) || (c = ((cx5) v).c()) == null) ? v instanceof jp2 ? ((jp2) v).a : jx5Var.getCancellationException() : c;
    }

    @Override // rb1
    public final String y() {
        return "AwaitContinuation";
    }
}
