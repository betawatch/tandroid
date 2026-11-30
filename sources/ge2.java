// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ge2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xe2 b;

    public /* synthetic */ ge2(xe2 xe2Var, byte b) {
        this.a = b;
        this.b = xe2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xe2 xe2Var = this.b;
        switch (b) {
            case 0:
                xe2Var.q1.f();
                break;
            case 1:
                xe2Var.F0(true);
                break;
            case 2:
                cv1 cv1Var = xe2Var.u1;
                e c0 = k4b.c0(cv1Var.getMessagesController().M0(Long.valueOf(-cv1Var.a())), true);
                bg0 bg0Var = new bg0();
                bg0Var.a = true;
                c0.setResourceProvider(cv1Var.getResourceProvider());
                bg0Var.c = new jc((byte) 23);
                bg0Var.d = new ge2(xe2Var, (byte) 3);
                bg0Var.b = new ge2(xe2Var, (byte) 4);
                bg0Var.e = true;
                xe2Var.Q1 = c0;
                cv1Var.showAsSheet(c0, bg0Var);
                break;
            case 3:
                xe2Var.J0();
                break;
            case 4:
                xe2Var.Q1 = null;
                break;
            case 5:
                xe2Var.J0();
                break;
            case 6:
                xe2Var.Q1 = null;
                break;
            default:
                xe2Var.N1.c(xe2Var.z1);
                break;
        }
    }
}
