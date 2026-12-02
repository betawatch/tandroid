// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class gz5 extends vb1 {
    public final pz5 r;

    public gz5(wy2 wy2Var, pz5 pz5Var) {
        super(1, wy2Var);
        this.r = pz5Var;
    }

    @Override // vb1
    public final Throwable p(pz5 pz5Var) {
        Throwable c;
        Object v = this.r.v();
        return (!(v instanceof iz5) || (c = ((iz5) v).c()) == null) ? v instanceof or2 ? ((or2) v).a : pz5Var.getCancellationException() : c;
    }

    @Override // vb1
    public final String y() {
        return "AwaitContinuation";
    }
}
