// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ub2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hc2 b;

    public /* synthetic */ ub2(hc2 hc2Var, byte b) {
        this.a = b;
        this.b = hc2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hc2 hc2Var = this.b;
        switch (b) {
            case 0:
                wd wdVar = hc2Var.r;
                if (wdVar != null) {
                    wdVar.setOnCancelListener(new gt0(hc2Var, (byte) 7));
                    hc2Var.showDialog(hc2Var.r);
                    break;
                }
                break;
            case 1:
                hc2Var.getMessagesController().e3(0, hc2Var.F, true);
                break;
            default:
                hc2Var.getMessagesController().e3(0, hc2Var.F, true);
                break;
        }
    }
}
