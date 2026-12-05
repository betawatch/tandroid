// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c78 implements nd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g78 b;

    public /* synthetic */ c78(g78 g78Var, byte b) {
        this.a = b;
        this.b = g78Var;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        g78 g78Var = this.b;
        switch (b) {
            case 0:
                g78Var.c(true);
                g78Var.R.N1(null, 0, true);
                break;
            default:
                g78Var.c(true);
                g78Var.R.finishFragment();
                break;
        }
    }
}
