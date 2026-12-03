// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class hz5 extends wb1 {
    public final qz5 r;

    public hz5(xy2 xy2Var, qz5 qz5Var) {
        super(1, xy2Var);
        this.r = qz5Var;
    }

    @Override // wb1
    public final Throwable p(qz5 qz5Var) {
        Throwable c;
        Object v = this.r.v();
        return (!(v instanceof jz5) || (c = ((jz5) v).c()) == null) ? v instanceof pr2 ? ((pr2) v).a : qz5Var.getCancellationException() : c;
    }

    @Override // wb1
    public final String y() {
        return "AwaitContinuation";
    }
}
