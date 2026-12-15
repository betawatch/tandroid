// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nu8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pu8 b;

    public /* synthetic */ nu8(pu8 pu8Var, byte b) {
        this.a = b;
        this.b = pu8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pu8 pu8Var = this.b;
        switch (b) {
            case 0:
                String str = "https://t.me/giftcode/" + pu8Var.I2;
                nm3 nm3Var = new nm3(go4.j(3, "onlySelect", "dialogsType", true));
                nm3Var.E2 = new me8(pu8Var, str, (byte) 11);
                pu8Var.n1.presentFragment(nm3Var);
                pu8Var.dismiss();
                break;
            default:
                bu8 bu8Var = new bu8(pu8Var.n1, wkc.t0, null, null, null, pu8Var.H0);
                bu8Var.A2 = true;
                bu8Var.B2 = true;
                bu8Var.T1 = true;
                pu8Var.n1.showDialog(bu8Var);
                break;
        }
    }
}
