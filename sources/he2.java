// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class he2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ye2 b;

    public /* synthetic */ he2(ye2 ye2Var, byte b) {
        this.a = b;
        this.b = ye2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ye2 ye2Var = this.b;
        switch (b) {
            case 0:
                ye2Var.q1.f();
                break;
            case 1:
                ye2Var.F0(true);
                break;
            case 2:
                cv1 cv1Var = ye2Var.u1;
                e d0 = q5b.d0(cv1Var.getMessagesController().M0(Long.valueOf(-cv1Var.a())), true);
                bg0 bg0Var = new bg0();
                bg0Var.a = true;
                d0.setResourceProvider(cv1Var.getResourceProvider());
                bg0Var.c = new kc((byte) 23);
                bg0Var.d = new he2(ye2Var, (byte) 3);
                bg0Var.b = new he2(ye2Var, (byte) 4);
                bg0Var.e = true;
                ye2Var.Q1 = d0;
                cv1Var.showAsSheet(d0, bg0Var);
                break;
            case 3:
                ye2Var.J0();
                break;
            case 4:
                ye2Var.Q1 = null;
                break;
            case 5:
                ye2Var.J0();
                break;
            case 6:
                ye2Var.Q1 = null;
                break;
            default:
                ye2Var.N1.c(ye2Var.z1);
                break;
        }
    }
}
