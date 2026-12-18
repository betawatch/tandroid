// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l19 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n19 b;

    public /* synthetic */ l19(n19 n19Var, byte b) {
        this.a = b;
        this.b = n19Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n19 n19Var = this.b;
        switch (b) {
            case 0:
                String str = "https://t.me/giftcode/" + n19Var.L2;
                bp3 bp3Var = new bp3(nk4.k(3, "onlySelect", "dialogsType", true));
                bp3Var.H2 = new kk8(n19Var, str, (byte) 12);
                n19Var.q1.presentFragment(bp3Var);
                n19Var.dismiss();
                break;
            default:
                z09 z09Var = new z09(n19Var.q1, ztc.w0, null, null, null, n19Var.K0);
                z09Var.D2 = true;
                z09Var.E2 = true;
                z09Var.W1 = true;
                n19Var.q1.showDialog(z09Var);
                break;
        }
    }
}
