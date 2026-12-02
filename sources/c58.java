// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
