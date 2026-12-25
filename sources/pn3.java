// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eq3 b;

    public /* synthetic */ pn3(eq3 eq3Var, byte b) {
        this.a = b;
        this.b = eq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eq3 eq3Var = this.b;
        switch (b) {
            case 0:
                eq3Var.fragmentView.dispatchTouchEvent(cn.S());
                break;
            case 1:
                eq3Var.presentFragment(new ThemeActivity(1));
                break;
            case 2:
                eq3Var.getMessagesController().c5(eq3Var.E3(), false);
                break;
            case 3:
                if (LaunchActivity.R() != null) {
                    eq3Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                    break;
                }
                break;
            case 4:
                dq3[] dq3VarArr = eq3Var.i0;
                if (dq3VarArr != null) {
                    for (dq3 dq3Var : dq3VarArr) {
                        dq3Var.a.requestLayout();
                    }
                }
                eq3Var.w5();
                View view = eq3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 5:
                lp3 lp3Var = eq3Var.G0;
                if (lp3Var == null || !lp3Var.E0) {
                    eq3Var.b0.r.getText().clear();
                    cn.x1(eq3Var.b0.r);
                    eq3Var.b0.r.clearFocus();
                    eq3Var.c0.b(false);
                    break;
                } else {
                    lp3Var.R(false);
                    break;
                }
            case 6:
                if (eq3Var.W0 != 10) {
                    eq3Var.I3(false);
                }
                if (!eq3Var.P || !eq3Var.C3().H()) {
                    eq3Var.Z4(true, true);
                    break;
                } else {
                    eq3Var.I0.h();
                    break;
                }
                break;
            case 7:
                de2 de2Var = eq3Var.D1;
                if (de2Var != null) {
                    de2Var.d();
                }
                eq3Var.V2();
                eq3Var.W2();
                oo3 oo3Var = eq3Var.H1;
                if (oo3Var != null) {
                    oo3Var.setTranslationY(-eq3Var.w.d());
                    break;
                }
                break;
            case 8:
                eq3Var.E4();
                break;
            case 9:
                eq3Var.c4();
                break;
            case 10:
                eq3Var.getNotificationCenter().k(24, new Object[0]);
                break;
            case 11:
                eq3Var.p3();
                break;
            case 12:
                eq3Var.y5();
                break;
            case 13:
                eq3Var.Y3();
                break;
            case 14:
                eq3Var.T3();
                break;
            case 15:
                eq3Var.getMessagesController().B4(0L, "SETUP_LOGIN_EMAIL");
                break;
            case 16:
                ss5 ss5Var = eq3Var.u0;
                if (ss5Var != null) {
                    ss5Var.f(true);
                }
                eq3Var.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            case 17:
                eq3Var.i0[0].a.requestLayout();
                wo3 wo3Var = eq3Var.K3;
                gjc gjcVar = (wo3Var == null || !(wo3Var.getFragment() instanceof gjc)) ? null : (gjc) eq3Var.K3.getFragment();
                if (gjcVar != null) {
                    gjcVar.K0();
                }
                eq3Var.j3(false);
                eq3Var.w5();
                lp3 lp3Var2 = eq3Var.G0;
                if (lp3Var2 != null) {
                    lp3Var2.invalidate();
                    break;
                }
                break;
            case 18:
                eq3Var.G5();
                break;
            default:
                u51.e();
                eq3Var.presentFragment(new SessionsActivity(0));
                break;
        }
    }
}
