// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nk3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zm3 b;

    public /* synthetic */ nk3(zm3 zm3Var, byte b) {
        this.a = b;
        this.b = zm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zm3 zm3Var = this.b;
        switch (b) {
            case 0:
                zm3Var.fragmentView.dispatchTouchEvent(nm.S());
                break;
            case 1:
                zm3Var.presentFragment(new ThemeActivity(1));
                break;
            case 2:
                zm3Var.getMessagesController().d5(zm3Var.E3(), false);
                break;
            case 3:
                if (LaunchActivity.R() != null) {
                    zm3Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                    break;
                }
                break;
            case 4:
                ym3[] ym3VarArr = zm3Var.i0;
                if (ym3VarArr != null) {
                    for (ym3 ym3Var : ym3VarArr) {
                        ym3Var.a.requestLayout();
                    }
                }
                zm3Var.w5();
                View view = zm3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 5:
                hm3 hm3Var = zm3Var.G0;
                if (hm3Var == null || !hm3Var.E0) {
                    zm3Var.b0.r.getText().clear();
                    nm.x1(zm3Var.b0.r);
                    zm3Var.b0.r.clearFocus();
                    zm3Var.c0.b(false);
                    break;
                } else {
                    hm3Var.R(false);
                    break;
                }
            case 6:
                if (zm3Var.W0 != 10) {
                    zm3Var.I3(false);
                }
                if (!zm3Var.P || !zm3Var.C3().H()) {
                    zm3Var.Z4(true, true);
                    break;
                } else {
                    zm3Var.I0.h();
                    break;
                }
                break;
            case 7:
                tb2 tb2Var = zm3Var.D1;
                if (tb2Var != null) {
                    tb2Var.d();
                }
                zm3Var.V2();
                zm3Var.W2();
                ll3 ll3Var = zm3Var.H1;
                if (ll3Var != null) {
                    ll3Var.setTranslationY(-zm3Var.w.d());
                    break;
                }
                break;
            case 8:
                zm3Var.E4();
                break;
            case 9:
                zm3Var.c4();
                break;
            case 10:
                zm3Var.getNotificationCenter().k(24, new Object[0]);
                break;
            case 11:
                zm3Var.p3();
                break;
            case 12:
                zm3Var.y5();
                break;
            case 13:
                zm3Var.Y3();
                break;
            case 14:
                zm3Var.T3();
                break;
            case 15:
                zm3Var.getMessagesController().C4(0L, "SETUP_LOGIN_EMAIL");
                break;
            case 16:
                ym5 ym5Var = zm3Var.u0;
                if (ym5Var != null) {
                    ym5Var.f(true);
                }
                zm3Var.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            case 17:
                zm3Var.i0[0].a.requestLayout();
                tl3 tl3Var = zm3Var.K3;
                uue uueVar = (tl3Var == null || !(tl3Var.getFragment() instanceof uue)) ? null : (uue) zm3Var.K3.getFragment();
                if (uueVar != null) {
                    uueVar.K0();
                }
                zm3Var.j3(false);
                zm3Var.w5();
                hm3 hm3Var2 = zm3Var.G0;
                if (hm3Var2 != null) {
                    hm3Var2.invalidate();
                    break;
                }
                break;
            case 18:
                zm3Var.G5();
                break;
            default:
                n41.e();
                zm3Var.presentFragment(new SessionsActivity(0));
                break;
        }
    }
}
