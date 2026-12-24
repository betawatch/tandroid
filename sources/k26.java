// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class k26 extends gc1 {
    public final t26 r;

    public k26(nz2 nz2Var, t26 t26Var) {
        super(1, nz2Var);
        this.r = t26Var;
    }

    @Override // gc1
    public final Throwable p(t26 t26Var) {
        Throwable c;
        Object v = this.r.v();
        return (!(v instanceof m26) || (c = ((m26) v).c()) == null) ? v instanceof hs2 ? ((hs2) v).a : t26Var.getCancellationException() : c;
    }

    @Override // gc1
    public final String y() {
        return "AwaitContinuation";
    }
}
