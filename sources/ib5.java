// default package

import android.graphics.Typeface;
import android.provider.Settings;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ib5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd5 b;

    public /* synthetic */ ib5(rd5 rd5Var, byte b) {
        this.a = b;
        this.b = rd5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rd5 rd5Var = this.b;
        switch (b) {
            case 0:
                if (!rd5Var.e1()) {
                    LaunchActivity launchActivity = rd5Var.a2;
                    Typeface typeface = pm.a;
                    if (Settings.canDrawOverlays(launchActivity)) {
                        we5.j0 = false;
                        break;
                    }
                }
                break;
            case 1:
                rd5Var.K0();
                break;
            case 2:
                if (rd5Var.S2 != null && rd5Var.J3 && VoIPService.getSharedInstance() != null) {
                    try {
                        rd5Var.u1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    rd5Var.D1(1, true);
                    pm.i3(rd5Var.o4, 80L);
                    rd5Var.J3 = false;
                    rd5Var.K3 = true;
                    break;
                }
                break;
            case 3:
                int i = rd5Var.L3;
                if (i == 1 || i == 2 || i == 6 || i == 5) {
                    rd5Var.H1(true, false);
                    break;
                }
            case 4:
                rd5Var.dismiss();
                break;
            case 5:
                rd5Var.E1();
                pm.i3(rd5Var.w3, 1000L);
                break;
            case 6:
                v vVar = rd5Var.j2;
                if (vVar != null) {
                    vVar.show();
                    break;
                }
                break;
            case 7:
                rd5Var.K0();
                rd5Var.H0();
                rd5Var.F0();
                rd5Var.x1.setTranslationY((-rd5Var.v3.d()) + rd5Var.b.getPaddingBottom());
                rd5Var.y1.invalidate();
                rd5Var.L0();
                rd5Var.b.invalidate();
                break;
            case 8:
                gg7.w1(rd5Var.m1.a).k0(null);
                break;
            case 9:
                rd5Var.l1();
                break;
            default:
                rd5Var.l5 = null;
                rd5Var.z1(true);
                break;
        }
    }
}
