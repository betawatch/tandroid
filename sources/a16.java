// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class a16 extends gc1 {
    public final j16 r;

    public a16(gz2 gz2Var, j16 j16Var) {
        super(1, gz2Var);
        this.r = j16Var;
    }

    @Override // gc1
    public final Throwable p(j16 j16Var) {
        Throwable c;
        Object v = this.r.v();
        return (!(v instanceof c16) || (c = ((c16) v).c()) == null) ? v instanceof yr2 ? ((yr2) v).a : j16Var.getCancellationException() : c;
    }

    @Override // gc1
    public final String y() {
        return "AwaitContinuation";
    }
}
