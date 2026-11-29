// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class df2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uf2 b;

    public /* synthetic */ df2(uf2 uf2Var, byte b) {
        this.a = b;
        this.b = uf2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uf2 uf2Var = this.b;
        switch (b) {
            case 0:
                uf2Var.q1.f();
                break;
            case 1:
                uf2Var.F0(true);
                break;
            case 2:
                zv1 zv1Var = uf2Var.u1;
                e e0 = q4b.e0(zv1Var.getMessagesController().N0(Long.valueOf(-zv1Var.a())), true);
                ch0 ch0Var = new ch0();
                ch0Var.a = true;
                e0.setResourceProvider(zv1Var.getResourceProvider());
                ch0Var.c = new kd((byte) 23);
                ch0Var.d = new df2(uf2Var, (byte) 3);
                ch0Var.b = new df2(uf2Var, (byte) 4);
                ch0Var.e = true;
                uf2Var.Q1 = e0;
                zv1Var.showAsSheet(e0, ch0Var);
                break;
            case 3:
                uf2Var.J0();
                break;
            case 4:
                uf2Var.Q1 = null;
                break;
            case 5:
                uf2Var.J0();
                break;
            case 6:
                uf2Var.Q1 = null;
                break;
            default:
                uf2Var.N1.c(uf2Var.z1);
                break;
        }
    }
}
