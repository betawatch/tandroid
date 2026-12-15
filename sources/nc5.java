// default package

import android.graphics.Typeface;
import android.provider.Settings;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nc5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xf5 b;

    public /* synthetic */ nc5(xf5 xf5Var, byte b) {
        this.a = b;
        this.b = xf5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xf5 xf5Var = this.b;
        switch (b) {
            case 0:
                if (!xf5Var.d1()) {
                    LaunchActivity launchActivity = xf5Var.X1;
                    Typeface typeface = bm.a;
                    if (Settings.canDrawOverlays(launchActivity)) {
                        fh5.g0 = false;
                        break;
                    }
                }
                break;
            case 1:
                xf5Var.J0();
                break;
            case 2:
                if (xf5Var.P2 != null && xf5Var.G3 && VoIPService.getSharedInstance() != null) {
                    try {
                        xf5Var.r1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    xf5Var.C1(1, true);
                    bm.g3(xf5Var.l4, 80L);
                    xf5Var.G3 = false;
                    xf5Var.H3 = true;
                    break;
                }
                break;
            case 3:
                int i = xf5Var.I3;
                if (i == 1 || i == 2 || i == 6 || i == 5) {
                    xf5Var.G1(true, false);
                    break;
                }
            case 4:
                xf5Var.J0();
                xf5Var.G0();
                xf5Var.F0();
                xf5Var.u1.setTranslationY((-xf5Var.s3.d()) + xf5Var.b.getPaddingBottom());
                xf5Var.v1.invalidate();
                xf5Var.K0();
                xf5Var.b.invalidate();
                break;
            case 5:
                xf5Var.dismiss();
                break;
            case 6:
                xf5Var.D1();
                bm.g3(xf5Var.t3, 1000L);
                break;
            case 7:
                ye5 ye5Var = xf5Var.g2;
                if (ye5Var != null) {
                    ye5Var.show();
                    break;
                }
                break;
            case 8:
                xf5Var.i5 = null;
                xf5Var.y1(true);
                break;
            case 9:
                xf5Var.k1();
                break;
            default:
                oj7.s1(xf5Var.j1.a).j0(null);
                break;
        }
    }
}
