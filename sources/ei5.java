// default package

import android.graphics.Typeface;
import android.provider.Settings;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ei5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pl5 b;

    public /* synthetic */ ei5(pl5 pl5Var, byte b) {
        this.a = b;
        this.b = pl5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pl5 pl5Var = this.b;
        switch (b) {
            case 0:
                if (!pl5Var.e1()) {
                    LaunchActivity launchActivity = pl5Var.a2;
                    Typeface typeface = an.a;
                    if (Settings.canDrawOverlays(launchActivity)) {
                        wm5.j0 = false;
                        break;
                    }
                }
                break;
            case 1:
                pl5Var.K0();
                break;
            case 2:
                if (pl5Var.S2 != null && pl5Var.J3 && VoIPService.getSharedInstance() != null) {
                    try {
                        pl5Var.u1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    pl5Var.D1(1, true);
                    an.i3(pl5Var.o4, 80L);
                    pl5Var.J3 = false;
                    pl5Var.K3 = true;
                    break;
                }
                break;
            case 3:
                int i = pl5Var.L3;
                if (i == 1 || i == 2 || i == 6 || i == 5) {
                    pl5Var.H1(true, false);
                    break;
                }
            case 4:
                pl5Var.K0();
                pl5Var.H0();
                pl5Var.G0();
                pl5Var.x1.setTranslationY((-pl5Var.v3.d()) + pl5Var.b.getPaddingBottom());
                pl5Var.y1.invalidate();
                pl5Var.L0();
                pl5Var.b.invalidate();
                break;
            case 5:
                pl5Var.dismiss();
                break;
            case 6:
                pl5Var.E1();
                an.i3(pl5Var.w3, 1000L);
                break;
            case 7:
                qk5 qk5Var = pl5Var.j2;
                if (qk5Var != null) {
                    qk5Var.show();
                    break;
                }
                break;
            case 8:
                pl5Var.l5 = null;
                pl5Var.z1(true);
                break;
            case 9:
                pl5Var.l1();
                break;
            default:
                kq7.w1(pl5Var.m1.a).k0(null);
                break;
        }
    }
}
