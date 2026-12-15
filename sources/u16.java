// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class u16 extends jc1 {
    public final d26 r;

    public u16(qz2 qz2Var, d26 d26Var) {
        super(1, qz2Var);
        this.r = d26Var;
    }

    @Override // jc1
    public final Throwable p(d26 d26Var) {
        Throwable c;
        Object v = this.r.v();
        return (!(v instanceof w16) || (c = ((w16) v).c()) == null) ? v instanceof js2 ? ((js2) v).a : d26Var.getCancellationException() : c;
    }

    @Override // jc1
    public final String y() {
        return "AwaitContinuation";
    }
}
