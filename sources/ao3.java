// default package

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ao3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ho3 b;

    public /* synthetic */ ao3(ho3 ho3Var, byte b) {
        this.a = b;
        this.b = ho3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ko3 ko3Var;
        ko3 ko3Var2;
        ko3 ko3Var3;
        byte b = this.a;
        ho3 ho3Var = this.b;
        switch (b) {
            case 0:
                byte b2 = ho3Var.r;
                if ((b2 == 3 || b2 == 4) && !bh3.B(ho3Var.f.a.F3)) {
                    ho3Var.w.setIsland(true);
                    break;
                }
                break;
            case 1:
                iy1 iy1Var = ho3Var.f.a.F0;
                if (iy1Var != null) {
                    iy1Var.requestFocus();
                    break;
                }
                break;
            case 2:
                ChatActivityEnterView chatActivityEnterView = ho3Var.f.a;
                chatActivityEnterView.F1 = 0L;
                chatActivityEnterView.G1 = null;
                break;
            case 3:
                d dVar = ho3Var.f;
                String B = ho3Var.B();
                dl3 dl3Var = new dl3(ho3Var, (byte) 3);
                ChatActivityEnterView chatActivityEnterView2 = dVar.a;
                int i = ChatActivityEnterView.X7;
                chatActivityEnterView2.n1(B, dl3Var);
                break;
            case 4:
                iy1 iy1Var2 = ho3Var.f.a.F0;
                if (iy1Var2 != null) {
                    iy1Var2.requestFocus();
                    break;
                }
                break;
            case 5:
                if (ho3Var.r == 3 && (ko3Var = ho3Var.s) != null) {
                    ko3Var.e();
                    break;
                }
                break;
            case 6:
                if (ho3Var.r == 1) {
                    ho3Var.Q(true);
                    break;
                }
                break;
            case 7:
                if (ho3Var.r == 1) {
                    ho3Var.Q(false);
                    break;
                }
                break;
            case 8:
                ho3Var.b(0.0f, 320L, q53.h);
                gl.e3(new ao3(ho3Var, (byte) 11), 360L);
                break;
            case 9:
                if (!ho3Var.s()) {
                    ho3Var.f.d(null);
                    ho3Var.b(0.0f, 240L, q53.g);
                    break;
                }
                break;
            case 10:
                if (!ho3Var.s() && (ko3Var2 = ho3Var.s) != null) {
                    ko3Var2.setShown(false);
                    break;
                }
                break;
            default:
                if (!ho3Var.s() && (ko3Var3 = ho3Var.s) != null) {
                    ko3Var3.e();
                    break;
                }
                break;
        }
    }
}
