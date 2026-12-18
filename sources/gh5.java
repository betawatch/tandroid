// default package

import android.graphics.Typeface;
import android.provider.Settings;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gh5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rk5 b;

    public /* synthetic */ gh5(rk5 rk5Var, byte b) {
        this.a = b;
        this.b = rk5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rk5 rk5Var = this.b;
        switch (b) {
            case 0:
                if (!rk5Var.d1()) {
                    LaunchActivity launchActivity = rk5Var.a2;
                    Typeface typeface = cm.a;
                    if (Settings.canDrawOverlays(launchActivity)) {
                        yl5.j0 = false;
                        break;
                    }
                }
                break;
            case 1:
                rk5Var.J0();
                break;
            case 2:
                if (rk5Var.S2 != null && rk5Var.J3 && VoIPService.getSharedInstance() != null) {
                    try {
                        rk5Var.u1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    rk5Var.C1(1, true);
                    cm.g3(rk5Var.o4, 80L);
                    rk5Var.J3 = false;
                    rk5Var.K3 = true;
                    break;
                }
                break;
            case 3:
                int i = rk5Var.L3;
                if (i == 1 || i == 2 || i == 6 || i == 5) {
                    rk5Var.G1(true, false);
                    break;
                }
            case 4:
                rk5Var.J0();
                rk5Var.G0();
                rk5Var.F0();
                rk5Var.x1.setTranslationY((-rk5Var.v3.d()) + rk5Var.b.getPaddingBottom());
                rk5Var.y1.invalidate();
                rk5Var.K0();
                rk5Var.b.invalidate();
                break;
            case 5:
                rk5Var.dismiss();
                break;
            case 6:
                rk5Var.D1();
                cm.g3(rk5Var.w3, 1000L);
                break;
            case 7:
                rj5 rj5Var = rk5Var.j2;
                if (rj5Var != null) {
                    rj5Var.show();
                    break;
                }
                break;
            case 8:
                rk5Var.l5 = null;
                rk5Var.y1(true);
                break;
            case 9:
                rk5Var.k1();
                break;
            default:
                ep7.s1(rk5Var.m1.a).j0(null);
                break;
        }
    }
}
