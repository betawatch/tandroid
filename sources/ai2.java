// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ai2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ si2 b;

    public /* synthetic */ ai2(si2 si2Var, byte b) {
        this.a = b;
        this.b = si2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        si2 si2Var = this.b;
        switch (b) {
            case 0:
                si2Var.p1.f();
                break;
            case 1:
                si2Var.A0(true);
                break;
            case 2:
                qx1 qx1Var = si2Var.t1;
                e m0 = fkb.m0(qx1Var.getMessagesController().O0(Long.valueOf(-qx1Var.a())), true);
                ti0 ti0Var = new ti0();
                ti0Var.a = true;
                m0.setResourceProvider(qx1Var.getResourceProvider());
                ti0Var.c = new wd((byte) 23);
                ti0Var.d = new ai2(si2Var, (byte) 3);
                ti0Var.b = new ai2(si2Var, (byte) 4);
                ti0Var.e = true;
                si2Var.P1 = m0;
                qx1Var.showAsSheet(m0, ti0Var);
                break;
            case 3:
                si2Var.E0();
                break;
            case 4:
                si2Var.P1 = null;
                break;
            case 5:
                si2Var.E0();
                break;
            case 6:
                si2Var.P1 = null;
                break;
            default:
                si2Var.M1.c(si2Var.y1);
                break;
        }
    }
}
