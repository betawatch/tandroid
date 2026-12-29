// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class bw8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dw8 b;

    public /* synthetic */ bw8(dw8 dw8Var, byte b) {
        this.a = b;
        this.b = dw8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dw8 dw8Var = this.b;
        switch (b) {
            case 0:
                String str = "https://t.me/giftcode/" + dw8Var.L2;
                an3 an3Var = new an3(sh4.k(3, "onlySelect", "dialogsType", true));
                an3Var.H2 = new ve8(dw8Var, str, (byte) 15);
                dw8Var.q1.presentFragment(an3Var);
                dw8Var.dismiss();
                break;
            default:
                pv8 pv8Var = new pv8(dw8Var.q1, t9f.w0, null, null, null, dw8Var.K0);
                pv8Var.D2 = true;
                pv8Var.E2 = true;
                pv8Var.W1 = true;
                dw8Var.q1.showDialog(pv8Var);
                break;
        }
    }
}
