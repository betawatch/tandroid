// default package

import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class pw1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gx1 b;
    public final /* synthetic */ qh7 c;

    public /* synthetic */ pw1(gx1 gx1Var, qh7 qh7Var, byte b) {
        this.a = b;
        this.b = gx1Var;
        this.c = qh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qh7 qh7Var = this.c;
        gx1 gx1Var = this.b;
        switch (b) {
            case 0:
                wx1 wx1Var = gx1Var.a;
                wx1Var.o6();
                UndoView undoView = wx1Var.R3;
                if (undoView != null) {
                    undoView.k(0L, (wx1Var.e0.getVisibility() != 0 || wx1Var.X.getVisibility() == 0) ? 17 : 16, qh7Var.F0(), null, null, new pw1(gx1Var, qh7Var, (byte) 2));
                    break;
                }
                break;
            case 1:
                wx1 wx1Var2 = gx1Var.a;
                wx1Var2.Fc = qh7Var.i1();
                wx1Var2.Gc = 0;
                break;
            default:
                wx1 wx1Var3 = gx1Var.a;
                if (wx1Var3.x5()) {
                    cpa b2 = cpa.b(qh7Var.F0(), wx1Var3.p6, wx1Var3.J5, wx1Var3.q4, null, false, null, null, null, true, 0, 0, null, false);
                    b2.K = wx1Var3.e7();
                    wx1Var3.getSendMessagesHelper().q0(b2);
                    break;
                }
                break;
        }
    }
}
