// default package

import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kw1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ax1 b;
    public final /* synthetic */ hh7 c;

    public /* synthetic */ kw1(ax1 ax1Var, hh7 hh7Var, byte b) {
        this.a = b;
        this.b = ax1Var;
        this.c = hh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hh7 hh7Var = this.c;
        ax1 ax1Var = this.b;
        switch (b) {
            case 0:
                qx1 qx1Var = ax1Var.a;
                qx1Var.Gc = hh7Var.i1();
                qx1Var.Hc = 0;
                break;
            case 1:
                qx1 qx1Var2 = ax1Var.a;
                qx1Var2.o6();
                UndoView undoView = qx1Var2.R3;
                if (undoView != null) {
                    undoView.k(0L, (qx1Var2.e0.getVisibility() != 0 || qx1Var2.X.getVisibility() == 0) ? 17 : 16, hh7Var.F0(), null, null, new kw1(ax1Var, hh7Var, (byte) 2));
                    break;
                }
                break;
            default:
                qx1 qx1Var3 = ax1Var.a;
                if (qx1Var3.y5()) {
                    voa b2 = voa.b(hh7Var.F0(), qx1Var3.q6, qx1Var3.K5, qx1Var3.q4, null, false, null, null, null, true, 0, 0, null, false);
                    b2.K = qx1Var3.h7();
                    qx1Var3.getSendMessagesHelper().q0(b2);
                    break;
                }
                break;
        }
    }
}
