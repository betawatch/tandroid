// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eg2 b;

    public /* synthetic */ nf2(eg2 eg2Var, byte b) {
        this.a = b;
        this.b = eg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eg2 eg2Var = this.b;
        switch (b) {
            case 0:
                eg2Var.m1.f();
                break;
            case 1:
                eg2Var.z0(true);
                break;
            case 2:
                bw1 bw1Var = eg2Var.q1;
                e e0 = c9b.e0(bw1Var.getMessagesController().M0(Long.valueOf(-bw1Var.a())), true);
                zg0 zg0Var = new zg0();
                zg0Var.a = true;
                e0.setResourceProvider(bw1Var.getResourceProvider());
                zg0Var.c = new sc((byte) 23);
                zg0Var.d = new nf2(eg2Var, (byte) 3);
                zg0Var.b = new nf2(eg2Var, (byte) 4);
                zg0Var.e = true;
                eg2Var.M1 = e0;
                bw1Var.showAsSheet(e0, zg0Var);
                break;
            case 3:
                eg2Var.D0();
                break;
            case 4:
                eg2Var.M1 = null;
                break;
            case 5:
                eg2Var.D0();
                break;
            case 6:
                eg2Var.M1 = null;
                break;
            default:
                eg2Var.J1.c(eg2Var.v1);
                break;
        }
    }
}
