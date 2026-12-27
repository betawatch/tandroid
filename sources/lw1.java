// default package

import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lw1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bx1 b;
    public final /* synthetic */ vh7 c;

    public /* synthetic */ lw1(bx1 bx1Var, vh7 vh7Var, byte b) {
        this.a = b;
        this.b = bx1Var;
        this.c = vh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vh7 vh7Var = this.c;
        bx1 bx1Var = this.b;
        switch (b) {
            case 0:
                rx1 rx1Var = bx1Var.a;
                rx1Var.Gc = vh7Var.i1();
                rx1Var.Hc = 0;
                break;
            case 1:
                rx1 rx1Var2 = bx1Var.a;
                rx1Var2.o6();
                UndoView undoView = rx1Var2.R3;
                if (undoView != null) {
                    undoView.k(0L, (rx1Var2.e0.getVisibility() != 0 || rx1Var2.X.getVisibility() == 0) ? 17 : 16, vh7Var.F0(), null, null, new lw1(bx1Var, vh7Var, (byte) 2));
                    break;
                }
                break;
            default:
                rx1 rx1Var3 = bx1Var.a;
                if (rx1Var3.y5()) {
                    upa b2 = upa.b(vh7Var.F0(), rx1Var3.q6, rx1Var3.K5, rx1Var3.q4, null, false, null, null, null, true, 0, 0, null, false);
                    b2.K = rx1Var3.h7();
                    rx1Var3.getSendMessagesHelper().q0(b2);
                    break;
                }
                break;
        }
    }
}
