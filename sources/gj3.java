// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class gj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xl3 b;

    public /* synthetic */ gj3(xl3 xl3Var, byte b) {
        this.a = b;
        this.b = xl3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xl3 xl3Var = this.b;
        switch (b) {
            case 0:
                xl3Var.fragmentView.dispatchTouchEvent(ul.S());
                break;
            case 1:
                xl3Var.presentFragment(new ThemeActivity(1));
                break;
            case 2:
                xl3Var.getMessagesController().X4(xl3Var.w3(), false);
                break;
            case 3:
                if (LaunchActivity.Q() != null) {
                    xl3Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                    break;
                }
                break;
            case 4:
                wl3[] wl3VarArr = xl3Var.f0;
                if (wl3VarArr != null) {
                    for (wl3 wl3Var : wl3VarArr) {
                        wl3Var.a.requestLayout();
                    }
                }
                xl3Var.o5();
                View view = xl3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 5:
                el3 el3Var = xl3Var.D0;
                if (el3Var == null || !el3Var.B0) {
                    xl3Var.Y.r.getText().clear();
                    ul.v1(xl3Var.Y.r);
                    xl3Var.Y.r.clearFocus();
                    xl3Var.Z.b(false);
                    break;
                } else {
                    el3Var.R(false);
                    break;
                }
            case 6:
                if (xl3Var.T0 != 10) {
                    xl3Var.A3(false);
                }
                if (!xl3Var.M || !xl3Var.u3().H()) {
                    xl3Var.R4(true, true);
                    break;
                } else {
                    xl3Var.F0.h();
                    break;
                }
                break;
            case 7:
                tb2 tb2Var = xl3Var.A1;
                if (tb2Var != null) {
                    tb2Var.d();
                }
                xl3Var.N2();
                xl3Var.O2();
                hk3 hk3Var = xl3Var.E1;
                if (hk3Var != null) {
                    hk3Var.setTranslationY(-xl3Var.w.d());
                    break;
                }
                break;
            case 8:
                xl3Var.w4();
                break;
            case 9:
                xl3Var.U3();
                break;
            case 10:
                xl3Var.getNotificationCenter().k(24, new Object[0]);
                break;
            case 11:
                xl3Var.h3();
                break;
            case 12:
                xl3Var.q5();
                break;
            case 13:
                xl3Var.Q3();
                break;
            case 14:
                xl3Var.L3();
                break;
            case 15:
                xl3Var.getMessagesController().w4(0L, "SETUP_LOGIN_EMAIL");
                break;
            case 16:
                uk5 uk5Var = xl3Var.r0;
                if (uk5Var != null) {
                    uk5Var.f(true);
                }
                xl3Var.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            case 17:
                xl3Var.f0[0].a.requestLayout();
                pk3 pk3Var = xl3Var.H3;
                l7c l7cVar = (pk3Var == null || !(pk3Var.getFragment() instanceof l7c)) ? null : (l7c) xl3Var.H3.getFragment();
                if (l7cVar != null) {
                    l7cVar.C0();
                }
                xl3Var.b3(false);
                xl3Var.o5();
                el3 el3Var2 = xl3Var.D0;
                if (el3Var2 != null) {
                    el3Var2.invalidate();
                    break;
                }
                break;
            case 18:
                xl3Var.y5();
                break;
            default:
                z31.e();
                xl3Var.presentFragment(new SessionsActivity(0));
                break;
        }
    }
}
