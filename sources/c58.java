// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c58 implements ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h58 b;

    public /* synthetic */ c58(h58 h58Var, byte b) {
        this.a = b;
        this.b = h58Var;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        h58 h58Var = this.b;
        switch (b) {
            case 0:
                h58Var.c(true);
                h58Var.R.N1(null, 0, true);
                break;
            default:
                h58Var.c(true);
                h58Var.R.finishFragment();
                break;
        }
    }
}
