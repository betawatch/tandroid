// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ii2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aj2 b;

    public /* synthetic */ ii2(aj2 aj2Var, byte b) {
        this.a = b;
        this.b = aj2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        aj2 aj2Var = this.b;
        switch (b) {
            case 0:
                aj2Var.p1.f();
                break;
            case 1:
                aj2Var.A0(true);
                break;
            case 2:
                wx1 wx1Var = aj2Var.t1;
                e l0 = mkb.l0(wx1Var.getMessagesController().O0(Long.valueOf(-wx1Var.a())), true);
                wi0 wi0Var = new wi0();
                wi0Var.a = true;
                l0.setResourceProvider(wx1Var.getResourceProvider());
                wi0Var.c = new wd((byte) 23);
                wi0Var.d = new ii2(aj2Var, (byte) 3);
                wi0Var.b = new ii2(aj2Var, (byte) 4);
                wi0Var.e = true;
                aj2Var.P1 = l0;
                wx1Var.showAsSheet(l0, wi0Var);
                break;
            case 3:
                aj2Var.E0();
                break;
            case 4:
                aj2Var.P1 = null;
                break;
            case 5:
                aj2Var.E0();
                break;
            case 6:
                aj2Var.P1 = null;
                break;
            default:
                aj2Var.M1.c(aj2Var.y1);
                break;
        }
    }
}
