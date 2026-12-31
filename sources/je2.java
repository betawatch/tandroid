// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class je2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ we2 b;

    public /* synthetic */ je2(we2 we2Var, byte b) {
        this.a = b;
        this.b = we2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        we2 we2Var = this.b;
        switch (b) {
            case 0:
                we2Var.p1.f();
                break;
            case 1:
                we2Var.z0(true);
                break;
            case 2:
                wu1 wu1Var = we2Var.t1;
                e l0 = t4b.l0(true, wu1Var.getMessagesController().O0(Long.valueOf(-wu1Var.a())));
                uh0 uh0Var = new uh0();
                uh0Var.a = true;
                l0.setResourceProvider(wu1Var.getResourceProvider());
                uh0Var.c = new ud((byte) 23);
                uh0Var.d = new je2(we2Var, (byte) 3);
                uh0Var.b = new je2(we2Var, (byte) 4);
                uh0Var.e = true;
                we2Var.P1 = l0;
                wu1Var.showAsSheet(l0, uh0Var);
                break;
            case 3:
                we2Var.D0();
                break;
            case 4:
                we2Var.P1 = null;
                break;
            case 5:
                we2Var.D0();
                break;
            case 6:
                we2Var.P1 = null;
                break;
            default:
                we2Var.M1.c(we2Var.y1);
                break;
        }
    }
}
