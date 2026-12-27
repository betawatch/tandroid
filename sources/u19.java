// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u19 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w19 b;

    public /* synthetic */ u19(w19 w19Var, byte b) {
        this.a = b;
        this.b = w19Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w19 w19Var = this.b;
        switch (b) {
            case 0:
                String str = "https://t.me/giftcode/" + w19Var.L2;
                yp3 yp3Var = new yp3(jl4.k(3, "onlySelect", "dialogsType", true));
                yp3Var.H2 = new hk8(w19Var, str, (byte) 14);
                w19Var.q1.presentFragment(yp3Var);
                w19Var.dismiss();
                break;
            default:
                j19 j19Var = new j19(w19Var.q1, aee.w0, null, null, null, w19Var.K0);
                j19Var.D2 = true;
                j19Var.E2 = true;
                j19Var.W1 = true;
                w19Var.q1.showDialog(j19Var);
                break;
        }
    }
}
