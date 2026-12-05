// default package

import android.graphics.Typeface;
import android.provider.Settings;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aa5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nd5 b;

    public /* synthetic */ aa5(nd5 nd5Var, byte b) {
        this.a = b;
        this.b = nd5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nd5 nd5Var = this.b;
        switch (b) {
            case 0:
                if (!nd5Var.d1()) {
                    LaunchActivity launchActivity = nd5Var.X1;
                    Typeface typeface = pl.a;
                    if (Settings.canDrawOverlays(launchActivity)) {
                        ue5.g0 = false;
                        break;
                    }
                }
                break;
            case 1:
                nd5Var.J0();
                break;
            case 2:
                if (nd5Var.P2 != null && nd5Var.G3 && VoIPService.getSharedInstance() != null) {
                    try {
                        nd5Var.r1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    nd5Var.C1(1, true);
                    pl.f3(nd5Var.l4, 80L);
                    nd5Var.G3 = false;
                    nd5Var.H3 = true;
                    break;
                }
                break;
            case 3:
                int i = nd5Var.I3;
                if (i == 1 || i == 2 || i == 6 || i == 5) {
                    nd5Var.G1(true, false);
                    break;
                }
            case 4:
                nd5Var.J0();
                nd5Var.G0();
                nd5Var.F0();
                nd5Var.u1.setTranslationY((-nd5Var.s3.d()) + nd5Var.b.getPaddingBottom());
                nd5Var.v1.invalidate();
                nd5Var.K0();
                nd5Var.b.invalidate();
                break;
            case 5:
                nd5Var.dismiss();
                break;
            case 6:
                nd5Var.D1();
                pl.f3(nd5Var.t3, 1000L);
                break;
            case 7:
                nc5 nc5Var = nd5Var.g2;
                if (nc5Var != null) {
                    nc5Var.show();
                    break;
                }
                break;
            case 8:
                nd5Var.i5 = null;
                nd5Var.y1(true);
                break;
            case 9:
                nd5Var.k1();
                break;
            default:
                kh7.s1(nd5Var.j1.a).j0(null);
                break;
        }
    }
}
