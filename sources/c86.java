// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class c86 extends sd1 {
    public final l86 r;

    public c86(o13 o13Var, l86 l86Var) {
        super(1, o13Var);
        this.r = l86Var;
    }

    @Override // sd1
    public final Throwable p(l86 l86Var) {
        Throwable c;
        Object v = this.r.v();
        return (!(v instanceof e86) || (c = ((e86) v).c()) == null) ? v instanceof iu2 ? ((iu2) v).a : l86Var.getCancellationException() : c;
    }

    @Override // sd1
    public final String y() {
        return "AwaitContinuation";
    }
}
