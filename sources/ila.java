// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ila implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nma b;

    public /* synthetic */ ila(nma nmaVar, byte b) {
        this.a = b;
        this.b = nmaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nma nmaVar = this.b;
        switch (b) {
            case 0:
                nmaVar.r2 = true;
                bu4 bu4Var = nmaVar.p2;
                bu4Var.r.setText("");
                bm.H3(bu4Var.r);
                break;
            default:
                lm6 lm6Var = new lm6((byte) 25);
                if (!nmaVar.d) {
                    lm6Var.run();
                    break;
                } else {
                    bu4 bu4Var2 = nmaVar.p2;
                    if (bu4Var2 != null) {
                        bm.w1(bu4Var2.r);
                    }
                    bm.g3(lm6Var, 300L);
                    break;
                }
        }
    }
}
