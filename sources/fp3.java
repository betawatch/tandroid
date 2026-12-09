// default package

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lp3 b;

    public /* synthetic */ fp3(lp3 lp3Var, byte b) {
        this.a = b;
        this.b = lp3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        op3 op3Var;
        op3 op3Var2;
        op3 op3Var3;
        byte b = this.a;
        lp3 lp3Var = this.b;
        switch (b) {
            case 0:
                byte b2 = lp3Var.r;
                if ((b2 == 3 || b2 == 4) && !gi3.B(lp3Var.f.a.F3)) {
                    lp3Var.w.setIsland(true);
                    break;
                }
                break;
            case 1:
                ez1 ez1Var = lp3Var.f.a.F0;
                if (ez1Var != null) {
                    ez1Var.requestFocus();
                    break;
                }
                break;
            case 2:
                ChatActivityEnterView chatActivityEnterView = lp3Var.f.a;
                chatActivityEnterView.F1 = 0L;
                chatActivityEnterView.G1 = null;
                break;
            case 3:
                d dVar = lp3Var.f;
                String B = lp3Var.B();
                gm3 gm3Var = new gm3(lp3Var, (byte) 3);
                ChatActivityEnterView chatActivityEnterView2 = dVar.a;
                int i = ChatActivityEnterView.W7;
                chatActivityEnterView2.m1(B, gm3Var);
                break;
            case 4:
                ez1 ez1Var2 = lp3Var.f.a.F0;
                if (ez1Var2 != null) {
                    ez1Var2.requestFocus();
                    break;
                }
                break;
            case 5:
                if (lp3Var.r == 3 && (op3Var = lp3Var.s) != null) {
                    op3Var.e();
                    break;
                }
                break;
            case 6:
                if (lp3Var.r == 1) {
                    lp3Var.Q(true);
                    break;
                }
                break;
            case 7:
                if (lp3Var.r == 1) {
                    lp3Var.Q(false);
                    break;
                }
                break;
            case 8:
                lp3Var.b(0.0f, 320L, t63.h);
                bm.g3(new fp3(lp3Var, (byte) 11), 360L);
                break;
            case 9:
                if (!lp3Var.s()) {
                    lp3Var.f.d(null);
                    lp3Var.b(0.0f, 240L, t63.g);
                    break;
                }
                break;
            case 10:
                if (!lp3Var.s() && (op3Var2 = lp3Var.s) != null) {
                    op3Var2.setShown(false);
                    break;
                }
                break;
            default:
                if (!lp3Var.s() && (op3Var3 = lp3Var.s) != null) {
                    op3Var3.e();
                    break;
                }
                break;
        }
    }
}
