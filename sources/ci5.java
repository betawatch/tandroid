// default package

import android.graphics.Typeface;
import android.provider.Settings;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ci5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nl5 b;

    public /* synthetic */ ci5(nl5 nl5Var, byte b) {
        this.a = b;
        this.b = nl5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nl5 nl5Var = this.b;
        switch (b) {
            case 0:
                if (!nl5Var.e1()) {
                    LaunchActivity launchActivity = nl5Var.a2;
                    Typeface typeface = an.a;
                    if (Settings.canDrawOverlays(launchActivity)) {
                        um5.j0 = false;
                        break;
                    }
                }
                break;
            case 1:
                nl5Var.K0();
                break;
            case 2:
                if (nl5Var.S2 != null && nl5Var.J3 && VoIPService.getSharedInstance() != null) {
                    try {
                        nl5Var.u1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    nl5Var.D1(1, true);
                    an.i3(nl5Var.o4, 80L);
                    nl5Var.J3 = false;
                    nl5Var.K3 = true;
                    break;
                }
                break;
            case 3:
                int i = nl5Var.L3;
                if (i == 1 || i == 2 || i == 6 || i == 5) {
                    nl5Var.H1(true, false);
                    break;
                }
            case 4:
                nl5Var.K0();
                nl5Var.H0();
                nl5Var.G0();
                nl5Var.x1.setTranslationY((-nl5Var.v3.d()) + nl5Var.b.getPaddingBottom());
                nl5Var.y1.invalidate();
                nl5Var.L0();
                nl5Var.b.invalidate();
                break;
            case 5:
                nl5Var.dismiss();
                break;
            case 6:
                nl5Var.E1();
                an.i3(nl5Var.w3, 1000L);
                break;
            case 7:
                ok5 ok5Var = nl5Var.j2;
                if (ok5Var != null) {
                    ok5Var.show();
                    break;
                }
                break;
            case 8:
                nl5Var.l5 = null;
                nl5Var.z1(true);
                break;
            case 9:
                nl5Var.l1();
                break;
            default:
                wp7.w1(nl5Var.m1.a).k0(null);
                break;
        }
    }
}
