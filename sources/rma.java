// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wna b;

    public /* synthetic */ rma(wna wnaVar, byte b) {
        this.a = b;
        this.b = wnaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wna wnaVar = this.b;
        switch (b) {
            case 0:
                wnaVar.r2 = true;
                pu4 pu4Var = wnaVar.p2;
                pu4Var.r.setText("");
                bm.H3(pu4Var.r);
                break;
            default:
                nn6 nn6Var = new nn6((byte) 24);
                if (!wnaVar.d) {
                    nn6Var.run();
                    break;
                } else {
                    pu4 pu4Var2 = wnaVar.p2;
                    if (pu4Var2 != null) {
                        bm.w1(pu4Var2.r);
                    }
                    bm.g3(nn6Var, 300L);
                    break;
                }
        }
    }
}
