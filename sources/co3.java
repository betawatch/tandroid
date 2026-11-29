// default package

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class co3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ io3 b;

    public /* synthetic */ co3(io3 io3Var, byte b) {
        this.a = b;
        this.b = io3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lo3 lo3Var;
        lo3 lo3Var2;
        lo3 lo3Var3;
        byte b = this.a;
        io3 io3Var = this.b;
        switch (b) {
            case 0:
                byte b2 = io3Var.r;
                if ((b2 == 3 || b2 == 4) && !fh3.B(io3Var.f.a.F3)) {
                    io3Var.w.setIsland(true);
                    break;
                }
                break;
            case 1:
                ty1 ty1Var = io3Var.f.a.F0;
                if (ty1Var != null) {
                    ty1Var.requestFocus();
                    break;
                }
                break;
            case 2:
                ChatActivityEnterView chatActivityEnterView = io3Var.f.a;
                chatActivityEnterView.F1 = 0L;
                chatActivityEnterView.G1 = null;
                break;
            case 3:
                d dVar = io3Var.f;
                String B = io3Var.B();
                gl3 gl3Var = new gl3(io3Var, (byte) 3);
                ChatActivityEnterView chatActivityEnterView2 = dVar.a;
                int i = ChatActivityEnterView.f8;
                chatActivityEnterView2.p1(B, gl3Var);
                break;
            case 4:
                ty1 ty1Var2 = io3Var.f.a.F0;
                if (ty1Var2 != null) {
                    ty1Var2.requestFocus();
                    break;
                }
                break;
            case 5:
                if (io3Var.r == 3 && (lo3Var = io3Var.s) != null) {
                    lo3Var.e();
                    break;
                }
                break;
            case 6:
                if (io3Var.r == 1) {
                    io3Var.Q(true);
                    break;
                }
                break;
            case 7:
                if (io3Var.r == 1) {
                    io3Var.Q(false);
                    break;
                }
                break;
            case 8:
                io3Var.b(0.0f, 320L, r53.h);
                hm.d3(new co3(io3Var, (byte) 11), 360L);
                break;
            case 9:
                if (!io3Var.s()) {
                    io3Var.f.d(null);
                    io3Var.b(0.0f, 240L, r53.g);
                    break;
                }
                break;
            case 10:
                if (!io3Var.s() && (lo3Var2 = io3Var.s) != null) {
                    lo3Var2.setShown(false);
                    break;
                }
                break;
            default:
                if (!io3Var.s() && (lo3Var3 = io3Var.s) != null) {
                    lo3Var3.e();
                    break;
                }
                break;
        }
    }
}
