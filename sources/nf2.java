// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                e e0 = p7b.e0(bw1Var.getMessagesController().M0(Long.valueOf(-bw1Var.a())), true);
                yg0 yg0Var = new yg0();
                yg0Var.a = true;
                e0.setResourceProvider(bw1Var.getResourceProvider());
                yg0Var.c = new rc((byte) 23);
                yg0Var.d = new nf2(eg2Var, (byte) 3);
                yg0Var.b = new nf2(eg2Var, (byte) 4);
                yg0Var.e = true;
                eg2Var.M1 = e0;
                bw1Var.showAsSheet(e0, yg0Var);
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
