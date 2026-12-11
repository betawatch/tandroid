// default package

import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.d;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ep3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kp3 b;

    public /* synthetic */ ep3(kp3 kp3Var, byte b) {
        this.a = b;
        this.b = kp3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        np3 np3Var;
        np3 np3Var2;
        np3 np3Var3;
        byte b = this.a;
        kp3 kp3Var = this.b;
        switch (b) {
            case 0:
                byte b2 = kp3Var.r;
                if ((b2 == 3 || b2 == 4) && !fi3.B(kp3Var.f.a.F3)) {
                    kp3Var.w.setIsland(true);
                    break;
                }
                break;
            case 1:
                az1 az1Var = kp3Var.f.a.F0;
                if (az1Var != null) {
                    az1Var.requestFocus();
                    break;
                }
                break;
            case 2:
                ChatActivityEnterView chatActivityEnterView = kp3Var.f.a;
                chatActivityEnterView.F1 = 0L;
                chatActivityEnterView.G1 = null;
                break;
            case 3:
                d dVar = kp3Var.f;
                String B = kp3Var.B();
                fm3 fm3Var = new fm3(kp3Var, (byte) 3);
                ChatActivityEnterView chatActivityEnterView2 = dVar.a;
                int i = ChatActivityEnterView.W7;
                chatActivityEnterView2.m1(B, fm3Var);
                break;
            case 4:
                az1 az1Var2 = kp3Var.f.a.F0;
                if (az1Var2 != null) {
                    az1Var2.requestFocus();
                    break;
                }
                break;
            case 5:
                if (kp3Var.r == 3 && (np3Var = kp3Var.s) != null) {
                    np3Var.e();
                    break;
                }
                break;
            case 6:
                if (kp3Var.r == 1) {
                    kp3Var.Q(true);
                    break;
                }
                break;
            case 7:
                if (kp3Var.r == 1) {
                    kp3Var.Q(false);
                    break;
                }
                break;
            case 8:
                kp3Var.b(0.0f, 320L, r63.h);
                am.g3(new ep3(kp3Var, (byte) 11), 360L);
                break;
            case 9:
                if (!kp3Var.s()) {
                    kp3Var.f.d(null);
                    kp3Var.b(0.0f, 240L, r63.g);
                    break;
                }
                break;
            case 10:
                if (!kp3Var.s() && (np3Var2 = kp3Var.s) != null) {
                    np3Var2.setShown(false);
                    break;
                }
                break;
            default:
                if (!kp3Var.s() && (np3Var3 = kp3Var.s) != null) {
                    np3Var3.e();
                    break;
                }
                break;
        }
    }
}
