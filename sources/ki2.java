// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ki2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cj2 b;

    public /* synthetic */ ki2(cj2 cj2Var, byte b) {
        this.a = b;
        this.b = cj2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cj2 cj2Var = this.b;
        switch (b) {
            case 0:
                cj2Var.p1.f();
                break;
            case 1:
                cj2Var.A0(true);
                break;
            case 2:
                yx1 yx1Var = cj2Var.t1;
                e l0 = llb.l0(yx1Var.getMessagesController().N0(Long.valueOf(-yx1Var.a())), true);
                wi0 wi0Var = new wi0();
                wi0Var.a = true;
                l0.setResourceProvider(yx1Var.getResourceProvider());
                wi0Var.c = new wd((byte) 23);
                wi0Var.d = new ki2(cj2Var, (byte) 3);
                wi0Var.b = new ki2(cj2Var, (byte) 4);
                wi0Var.e = true;
                cj2Var.P1 = l0;
                yx1Var.showAsSheet(l0, wi0Var);
                break;
            case 3:
                cj2Var.E0();
                break;
            case 4:
                cj2Var.P1 = null;
                break;
            case 5:
                cj2Var.E0();
                break;
            case 6:
                cj2Var.P1 = null;
                break;
            default:
                cj2Var.M1.c(cj2Var.y1);
                break;
        }
    }
}
