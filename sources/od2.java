// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class od2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ be2 b;

    public /* synthetic */ od2(be2 be2Var, byte b) {
        this.a = b;
        this.b = be2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        be2 be2Var = this.b;
        switch (b) {
            case 0:
                be2Var.p1.f();
                break;
            case 1:
                be2Var.A0(true);
                break;
            case 2:
                ku1 ku1Var = be2Var.t1;
                e k0 = tza.k0(true, ku1Var.getMessagesController().O0(Long.valueOf(-ku1Var.a())));
                th0 th0Var = new th0();
                th0Var.a = true;
                k0.setResourceProvider(ku1Var.getResourceProvider());
                th0Var.c = new ud((byte) 23);
                th0Var.d = new od2(be2Var, (byte) 3);
                th0Var.b = new od2(be2Var, (byte) 4);
                th0Var.e = true;
                be2Var.P1 = k0;
                ku1Var.showAsSheet(k0, th0Var);
                break;
            case 3:
                be2Var.E0();
                break;
            case 4:
                be2Var.P1 = null;
                break;
            case 5:
                be2Var.E0();
                break;
            case 6:
                be2Var.P1 = null;
                break;
            default:
                be2Var.M1.c(be2Var.y1);
                break;
        }
    }
}
