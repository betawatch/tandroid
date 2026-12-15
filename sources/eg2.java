// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eg2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg2 b;

    public /* synthetic */ eg2(vg2 vg2Var, byte b) {
        this.a = b;
        this.b = vg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vg2 vg2Var = this.b;
        switch (b) {
            case 0:
                vg2Var.m1.f();
                break;
            case 1:
                vg2Var.z0(true);
                break;
            case 2:
                gw1 gw1Var = vg2Var.q1;
                e f0 = tbb.f0(gw1Var.getMessagesController().M0(Long.valueOf(-gw1Var.a())), true);
                kh0 kh0Var = new kh0();
                kh0Var.a = true;
                f0.setResourceProvider(gw1Var.getResourceProvider());
                kh0Var.c = new vc((byte) 23);
                kh0Var.d = new eg2(vg2Var, (byte) 3);
                kh0Var.b = new eg2(vg2Var, (byte) 4);
                kh0Var.e = true;
                vg2Var.M1 = f0;
                gw1Var.showAsSheet(f0, kh0Var);
                break;
            case 3:
                vg2Var.D0();
                break;
            case 4:
                vg2Var.M1 = null;
                break;
            case 5:
                vg2Var.D0();
                break;
            case 6:
                vg2Var.M1 = null;
                break;
            default:
                vg2Var.J1.c(vg2Var.v1);
                break;
        }
    }
}
