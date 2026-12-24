// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gq3 b;

    public /* synthetic */ rn3(gq3 gq3Var, byte b) {
        this.a = b;
        this.b = gq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gq3 gq3Var = this.b;
        switch (b) {
            case 0:
                gq3Var.fragmentView.dispatchTouchEvent(cn.S());
                break;
            case 1:
                gq3Var.presentFragment(new ThemeActivity(1));
                break;
            case 2:
                gq3Var.getMessagesController().b5(gq3Var.E3(), false);
                break;
            case 3:
                if (LaunchActivity.R() != null) {
                    gq3Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                    break;
                }
                break;
            case 4:
                fq3[] fq3VarArr = gq3Var.i0;
                if (fq3VarArr != null) {
                    for (fq3 fq3Var : fq3VarArr) {
                        fq3Var.a.requestLayout();
                    }
                }
                gq3Var.w5();
                View view = gq3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 5:
                np3 np3Var = gq3Var.G0;
                if (np3Var == null || !np3Var.E0) {
                    gq3Var.b0.r.getText().clear();
                    cn.x1(gq3Var.b0.r);
                    gq3Var.b0.r.clearFocus();
                    gq3Var.c0.b(false);
                    break;
                } else {
                    np3Var.R(false);
                    break;
                }
            case 6:
                if (gq3Var.W0 != 10) {
                    gq3Var.I3(false);
                }
                if (!gq3Var.P || !gq3Var.C3().H()) {
                    gq3Var.Z4(true, true);
                    break;
                } else {
                    gq3Var.I0.h();
                    break;
                }
                break;
            case 7:
                ee2 ee2Var = gq3Var.D1;
                if (ee2Var != null) {
                    ee2Var.d();
                }
                gq3Var.V2();
                gq3Var.W2();
                qo3 qo3Var = gq3Var.H1;
                if (qo3Var != null) {
                    qo3Var.setTranslationY(-gq3Var.w.d());
                    break;
                }
                break;
            case 8:
                gq3Var.E4();
                break;
            case 9:
                gq3Var.c4();
                break;
            case 10:
                gq3Var.getNotificationCenter().k(24, new Object[0]);
                break;
            case 11:
                gq3Var.p3();
                break;
            case 12:
                gq3Var.y5();
                break;
            case 13:
                gq3Var.Y3();
                break;
            case 14:
                gq3Var.T3();
                break;
            case 15:
                gq3Var.getMessagesController().A4(0L, "SETUP_LOGIN_EMAIL");
                break;
            case 16:
                ws5 ws5Var = gq3Var.u0;
                if (ws5Var != null) {
                    ws5Var.f(true);
                }
                gq3Var.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            case 17:
                gq3Var.i0[0].a.requestLayout();
                yo3 yo3Var = gq3Var.K3;
                qkc qkcVar = (yo3Var == null || !(yo3Var.getFragment() instanceof qkc)) ? null : (qkc) gq3Var.K3.getFragment();
                if (qkcVar != null) {
                    qkcVar.K0();
                }
                gq3Var.j3(false);
                gq3Var.w5();
                np3 np3Var2 = gq3Var.G0;
                if (np3Var2 != null) {
                    np3Var2.invalidate();
                    break;
                }
                break;
            case 18:
                gq3Var.G5();
                break;
            default:
                w51.e();
                gq3Var.presentFragment(new SessionsActivity(0));
                break;
        }
    }
}
