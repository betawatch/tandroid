// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class tf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ig2 b;

    public /* synthetic */ tf2(ig2 ig2Var, byte b) {
        this.a = b;
        this.b = ig2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ig2 ig2Var = this.b;
        switch (b) {
            case 0:
                ig2Var.p1.f();
                break;
            case 1:
                ig2Var.A0(true);
                break;
            case 2:
                yv1 yv1Var = ig2Var.t1;
                e m0 = sbb.m0(yv1Var.getMessagesController().O0(Long.valueOf(-yv1Var.a())), true);
                ai0 ai0Var = new ai0();
                ai0Var.a = true;
                m0.setResourceProvider(yv1Var.getResourceProvider());
                ai0Var.c = new sd((byte) 23);
                ai0Var.d = new tf2(ig2Var, (byte) 3);
                ai0Var.b = new tf2(ig2Var, (byte) 4);
                ai0Var.e = true;
                ig2Var.P1 = m0;
                yv1Var.showAsSheet(m0, ai0Var);
                break;
            case 3:
                ig2Var.E0();
                break;
            case 4:
                ig2Var.P1 = null;
                break;
            case 5:
                ig2Var.E0();
                break;
            case 6:
                ig2Var.P1 = null;
                break;
            default:
                ig2Var.M1.c(ig2Var.y1);
                break;
        }
    }
}
