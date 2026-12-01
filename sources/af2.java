// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class af2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rf2 b;

    public /* synthetic */ af2(rf2 rf2Var, byte b) {
        this.a = b;
        this.b = rf2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rf2 rf2Var = this.b;
        switch (b) {
            case 0:
                rf2Var.m1.f();
                break;
            case 1:
                rf2Var.z0(true);
                break;
            case 2:
                ov1 ov1Var = rf2Var.q1;
                e e0 = w6b.e0(ov1Var.getMessagesController().M0(Long.valueOf(-ov1Var.a())), true);
                lg0 lg0Var = new lg0();
                lg0Var.a = true;
                e0.setResourceProvider(ov1Var.getResourceProvider());
                lg0Var.c = new jc((byte) 23);
                lg0Var.d = new af2(rf2Var, (byte) 3);
                lg0Var.b = new af2(rf2Var, (byte) 4);
                lg0Var.e = true;
                rf2Var.M1 = e0;
                ov1Var.showAsSheet(e0, lg0Var);
                break;
            case 3:
                rf2Var.D0();
                break;
            case 4:
                rf2Var.M1 = null;
                break;
            case 5:
                rf2Var.D0();
                break;
            case 6:
                rf2Var.M1 = null;
                break;
            default:
                rf2Var.J1.c(rf2Var.v1);
                break;
        }
    }
}
