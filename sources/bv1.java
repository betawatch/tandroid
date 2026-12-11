// default package

import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rv1 b;
    public final /* synthetic */ ca7 c;

    public /* synthetic */ bv1(rv1 rv1Var, ca7 ca7Var, byte b) {
        this.a = b;
        this.b = rv1Var;
        this.c = ca7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ca7 ca7Var = this.c;
        rv1 rv1Var = this.b;
        switch (b) {
            case 0:
                hw1 hw1Var = rv1Var.a;
                hw1Var.j6();
                UndoView undoView = hw1Var.N3;
                if (undoView != null) {
                    undoView.k(0L, (hw1Var.a0.getVisibility() != 0 || hw1Var.T.getVisibility() == 0) ? 17 : 16, ca7Var.C0(), null, null, new bv1(rv1Var, ca7Var, (byte) 2));
                    break;
                }
                break;
            case 1:
                hw1 hw1Var2 = rv1Var.a;
                hw1Var2.yc = ca7Var.f1();
                hw1Var2.zc = 0;
                break;
            default:
                hw1 hw1Var3 = rv1Var.a;
                if (hw1Var3.s5()) {
                    gfa b2 = gfa.b(ca7Var.C0(), hw1Var3.l6, hw1Var3.F5, hw1Var3.m4, null, false, null, null, null, true, 0, 0, null, false);
                    b2.K = hw1Var3.Y6();
                    hw1Var3.getSendMessagesHelper().q0(b2);
                    break;
                }
                break;
        }
    }
}
