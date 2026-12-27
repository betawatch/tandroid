// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class e86 extends td1 {
    public final n86 r;

    public e86(p13 p13Var, n86 n86Var) {
        super(1, p13Var);
        this.r = n86Var;
    }

    @Override // td1
    public final Throwable p(n86 n86Var) {
        Throwable c;
        Object v = this.r.v();
        return (!(v instanceof g86) || (c = ((g86) v).c()) == null) ? v instanceof ju2 ? ((ju2) v).a : n86Var.getCancellationException() : c;
    }

    @Override // td1
    public final String y() {
        return "AwaitContinuation";
    }
}
