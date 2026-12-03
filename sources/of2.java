// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class of2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg2 b;

    public /* synthetic */ of2(fg2 fg2Var, byte b) {
        this.a = b;
        this.b = fg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fg2 fg2Var = this.b;
        switch (b) {
            case 0:
                fg2Var.m1.f();
                break;
            case 1:
                fg2Var.z0(true);
                break;
            case 2:
                cw1 cw1Var = fg2Var.q1;
                e e0 = p7b.e0(cw1Var.getMessagesController().M0(Long.valueOf(-cw1Var.a())), true);
                zg0 zg0Var = new zg0();
                zg0Var.a = true;
                e0.setResourceProvider(cw1Var.getResourceProvider());
                zg0Var.c = new sc((byte) 23);
                zg0Var.d = new of2(fg2Var, (byte) 3);
                zg0Var.b = new of2(fg2Var, (byte) 4);
                zg0Var.e = true;
                fg2Var.M1 = e0;
                cw1Var.showAsSheet(e0, zg0Var);
                break;
            case 3:
                fg2Var.D0();
                break;
            case 4:
                fg2Var.M1 = null;
                break;
            case 5:
                fg2Var.D0();
                break;
            case 6:
                fg2Var.M1 = null;
                break;
            default:
                fg2Var.J1.c(fg2Var.v1);
                break;
        }
    }
}
