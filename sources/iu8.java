// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iu8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku8 b;

    public /* synthetic */ iu8(ku8 ku8Var, byte b) {
        this.a = b;
        this.b = ku8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ku8 ku8Var = this.b;
        switch (b) {
            case 0:
                String str = "https://t.me/giftcode/" + ku8Var.L2;
                zm3 zm3Var = new zm3(rh4.k(3, "onlySelect", "dialogsType", true));
                zm3Var.H2 = new ed8(ku8Var, str, (byte) 14);
                ku8Var.q1.presentFragment(zm3Var);
                ku8Var.dismiss();
                break;
            default:
                xt8 xt8Var = new xt8(ku8Var.q1, b6f.w0, null, null, null, ku8Var.K0);
                xt8Var.D2 = true;
                xt8Var.E2 = true;
                xt8Var.W1 = true;
                ku8Var.q1.showDialog(xt8Var);
                break;
        }
    }
}
