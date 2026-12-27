// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ti2 b;

    public /* synthetic */ bi2(ti2 ti2Var, byte b) {
        this.a = b;
        this.b = ti2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ti2 ti2Var = this.b;
        switch (b) {
            case 0:
                ti2Var.p1.f();
                break;
            case 1:
                ti2Var.A0(true);
                break;
            case 2:
                rx1 rx1Var = ti2Var.t1;
                e m0 = elb.m0(rx1Var.getMessagesController().O0(Long.valueOf(-rx1Var.a())), true);
                ti0 ti0Var = new ti0();
                ti0Var.a = true;
                m0.setResourceProvider(rx1Var.getResourceProvider());
                ti0Var.c = new wd((byte) 23);
                ti0Var.d = new bi2(ti2Var, (byte) 3);
                ti0Var.b = new bi2(ti2Var, (byte) 4);
                ti0Var.e = true;
                ti2Var.P1 = m0;
                rx1Var.showAsSheet(m0, ti0Var);
                break;
            case 3:
                ti2Var.E0();
                break;
            case 4:
                ti2Var.P1 = null;
                break;
            case 5:
                ti2Var.E0();
                break;
            case 6:
                ti2Var.P1 = null;
                break;
            default:
                ti2Var.M1.c(ti2Var.y1);
                break;
        }
    }
}
