// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tna b;

    public /* synthetic */ oma(tna tnaVar, byte b) {
        this.a = b;
        this.b = tnaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tna tnaVar = this.b;
        switch (b) {
            case 0:
                tnaVar.r2 = true;
                ou4 ou4Var = tnaVar.p2;
                ou4Var.r.setText("");
                bm.H3(ou4Var.r);
                break;
            default:
                kn6 kn6Var = new kn6((byte) 24);
                if (!tnaVar.d) {
                    kn6Var.run();
                    break;
                } else {
                    ou4 ou4Var2 = tnaVar.p2;
                    if (ou4Var2 != null) {
                        bm.w1(ou4Var2.r);
                    }
                    bm.g3(kn6Var, 300L);
                    break;
                }
        }
    }
}
