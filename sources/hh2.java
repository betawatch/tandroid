// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hh2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yh2 b;

    public /* synthetic */ hh2(yh2 yh2Var, byte b) {
        this.a = b;
        this.b = yh2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yh2 yh2Var = this.b;
        switch (b) {
            case 0:
                yh2Var.p1.f();
                break;
            case 1:
                yh2Var.y0(true);
                break;
            case 2:
                zw1 zw1Var = yh2Var.t1;
                e l0 = njb.l0(zw1Var.getMessagesController().M0(Long.valueOf(-zw1Var.a())), true);
                vh0 vh0Var = new vh0();
                vh0Var.a = true;
                l0.setResourceProvider(zw1Var.getResourceProvider());
                vh0Var.c = new vc((byte) 23);
                vh0Var.d = new hh2(yh2Var, (byte) 3);
                vh0Var.b = new hh2(yh2Var, (byte) 4);
                vh0Var.e = true;
                yh2Var.P1 = l0;
                zw1Var.showAsSheet(l0, vh0Var);
                break;
            case 3:
                yh2Var.D0();
                break;
            case 4:
                yh2Var.P1 = null;
                break;
            case 5:
                yh2Var.D0();
                break;
            case 6:
                yh2Var.P1 = null;
                break;
            default:
                yh2Var.M1.c(yh2Var.y1);
                break;
        }
    }
}
