// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class m86 extends zd1 {
    public final v86 r;

    public m86(x13 x13Var, v86 v86Var) {
        super(1, x13Var);
        this.r = v86Var;
    }

    @Override // zd1
    public final Throwable p(v86 v86Var) {
        Throwable c;
        Object v = this.r.v();
        return (!(v instanceof o86) || (c = ((o86) v).c()) == null) ? v instanceof ru2 ? ((ru2) v).a : v86Var.getCancellationException() : c;
    }

    @Override // zd1
    public final String y() {
        return "AwaitContinuation";
    }
}
