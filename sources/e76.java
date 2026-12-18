// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class e76 extends ad1 {
    public final n76 r;

    public e76(v03 v03Var, n76 n76Var) {
        super(1, v03Var);
        this.r = n76Var;
    }

    @Override // ad1
    public final Throwable p(n76 n76Var) {
        Throwable c;
        Object v = this.r.v();
        return (!(v instanceof g76) || (c = ((g76) v).c()) == null) ? v instanceof ot2 ? ((ot2) v).a : n76Var.getCancellationException() : c;
    }

    @Override // ad1
    public final String y() {
        return "AwaitContinuation";
    }
}
