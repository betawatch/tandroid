// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class rz5 extends wb1 {
    public final a06 r;

    public rz5(wy2 wy2Var, a06 a06Var) {
        super(1, wy2Var);
        this.r = a06Var;
    }

    @Override // wb1
    public final Throwable p(a06 a06Var) {
        Throwable c;
        Object v = this.r.v();
        return (!(v instanceof tz5) || (c = ((tz5) v).c()) == null) ? v instanceof pr2 ? ((pr2) v).a : a06Var.getCancellationException() : c;
    }

    @Override // wb1
    public final String y() {
        return "AwaitContinuation";
    }
}
