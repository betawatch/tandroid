// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hg2 b;

    public /* synthetic */ sf2(hg2 hg2Var, byte b) {
        this.a = b;
        this.b = hg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hg2 hg2Var = this.b;
        switch (b) {
            case 0:
                hg2Var.p1.f();
                break;
            case 1:
                hg2Var.A0(true);
                break;
            case 2:
                yv1 yv1Var = hg2Var.t1;
                e m0 = z9b.m0(yv1Var.getMessagesController().O0(Long.valueOf(-yv1Var.a())), true);
                ai0 ai0Var = new ai0();
                ai0Var.a = true;
                m0.setResourceProvider(yv1Var.getResourceProvider());
                ai0Var.c = new sd((byte) 23);
                ai0Var.d = new sf2(hg2Var, (byte) 3);
                ai0Var.b = new sf2(hg2Var, (byte) 4);
                ai0Var.e = true;
                hg2Var.P1 = m0;
                yv1Var.showAsSheet(m0, ai0Var);
                break;
            case 3:
                hg2Var.E0();
                break;
            case 4:
                hg2Var.P1 = null;
                break;
            case 5:
                hg2Var.E0();
                break;
            case 6:
                hg2Var.P1 = null;
                break;
            default:
                hg2Var.M1.c(hg2Var.y1);
                break;
        }
    }
}
