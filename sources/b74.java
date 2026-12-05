// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class b74 extends d74 {
    public final wb1 c;
    public final /* synthetic */ f74 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b74(f74 f74Var, long j, wb1 wb1Var) {
        super(j);
        this.d = f74Var;
        this.c = wb1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.C(this.d);
    }

    @Override // d74
    public final String toString() {
        return super.toString() + this.c;
    }
}
