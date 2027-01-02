// default package

import android.graphics.Typeface;
import android.provider.Settings;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class m95 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vb5 b;

    public /* synthetic */ m95(vb5 vb5Var, byte b) {
        this.a = b;
        this.b = vb5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vb5 vb5Var = this.b;
        switch (b) {
            case 0:
                if (!vb5Var.e1()) {
                    LaunchActivity launchActivity = vb5Var.a2;
                    Typeface typeface = pm.a;
                    if (Settings.canDrawOverlays(launchActivity)) {
                        ad5.j0 = false;
                        break;
                    }
                }
                break;
            case 1:
                vb5Var.K0();
                break;
            case 2:
                if (vb5Var.S2 != null && vb5Var.J3 && VoIPService.getSharedInstance() != null) {
                    try {
                        vb5Var.u1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    vb5Var.D1(1, true);
                    pm.i3(vb5Var.o4, 80L);
                    vb5Var.J3 = false;
                    vb5Var.K3 = true;
                    break;
                }
                break;
            case 3:
                int i = vb5Var.L3;
                if (i == 1 || i == 2 || i == 6 || i == 5) {
                    vb5Var.H1(true, false);
                    break;
                }
            case 4:
                vb5Var.dismiss();
                break;
            case 5:
                vb5Var.E1();
                pm.i3(vb5Var.w3, 1000L);
                break;
            case 6:
                v vVar = vb5Var.j2;
                if (vVar != null) {
                    vVar.show();
                    break;
                }
                break;
            case 7:
                vb5Var.K0();
                vb5Var.H0();
                vb5Var.G0();
                vb5Var.x1.setTranslationY((-vb5Var.v3.d()) + vb5Var.b.getPaddingBottom());
                vb5Var.y1.invalidate();
                vb5Var.L0();
                vb5Var.b.invalidate();
                break;
            case 8:
                rd7.w1(vb5Var.m1.a).k0(null);
                break;
            case 9:
                vb5Var.l1();
                break;
            default:
                vb5Var.l5 = null;
                vb5Var.z1(true);
                break;
        }
    }
}
