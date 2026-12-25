// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class j86 extends xd1 {
    public final s86 r;

    public j86(v13 v13Var, s86 s86Var) {
        super(1, v13Var);
        this.r = s86Var;
    }

    @Override // xd1
    public final Throwable p(s86 s86Var) {
        Throwable c;
        Object v = this.r.v();
        return (!(v instanceof l86) || (c = ((l86) v).c()) == null) ? v instanceof pu2 ? ((pu2) v).a : s86Var.getCancellationException() : c;
    }

    @Override // xd1
    public final String y() {
        return "AwaitContinuation";
    }
}
