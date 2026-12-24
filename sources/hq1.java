// default package

import android.os.SystemClock;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx1 b;

    public /* synthetic */ hq1(yx1 yx1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c8 c8Var;
        ws5 ws5Var;
        byte b = this.a;
        byte b2 = 8;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                yx1Var.Ya = null;
                yx1Var.Xa = -1;
                View view = yx1Var.fragmentView;
                if (view != null) {
                    view.requestLayout();
                    break;
                }
                break;
            case 1:
                yx1Var.getClass();
                ef efVar = new ef(3, yx1Var.Ma, yx1Var.getParentActivity());
                yx1Var.yc = efVar;
                efVar.setOnShowListener(new to1(yx1Var, (byte) 1));
                yx1Var.yc.setOnCancelListener(yx1Var.Ua);
                yx1Var.yc.r(500L);
                break;
            case 2:
                yx1Var.G9();
                break;
            case 3:
                yx1Var.C1.d(true);
                break;
            case 4:
                yx1Var.bd(false);
                break;
            case 5:
                yx1Var.f5();
                break;
            case 6:
                yx1Var.c6 = null;
                yx1Var.K6();
                break;
            case 7:
                yx1Var.c6 = null;
                yx1Var.K6();
                break;
            case 8:
                yx1Var.a = (yx1Var.a + 1) % 3;
                break;
            case 9:
                yx1Var.b = !yx1Var.b;
                break;
            case 10:
                yx1Var.Tc(true);
                yx1Var.Md(true);
                d61.z(yx1Var, 4, 0, yx1Var.Ma).j();
                break;
            case 11:
                yx1Var.oc = null;
                break;
            case 12:
                lu1 lu1Var = yx1Var.e0;
                if (lu1Var != null && yx1Var.Vd != null) {
                    boolean Z0 = lu1Var.Z0();
                    lu1 lu1Var2 = yx1Var.e0;
                    if (!Z0) {
                        lu1Var2.M1(false, false, false);
                        yx1Var.e0.n2();
                        ((fp0) yx1Var.Vd.b.c).a(true, true);
                        break;
                    } else {
                        lu1Var2.Q0(false);
                        cn.I3(yx1Var.Vd.a);
                        ((fp0) yx1Var.Vd.b.c).a(false, true);
                        break;
                    }
                }
                break;
            case 13:
                yx1Var.Qa();
                break;
            case 14:
                yx1Var.S5(true);
                break;
            case 15:
                yx1Var.S5(true);
                break;
            case 16:
                yx1Var.S5(false);
                z19 z19Var = new z19((e) yx1Var, 24, true);
                z19Var.q0 = false;
                z19Var.J0 = new ko1(yx1Var, b2);
                z19Var.show();
                break;
            case 17:
                yx1Var.E6(false, true, 0.0f);
                break;
            case 18:
                yx1Var.E6(false, true, 0.0f);
                break;
            case 19:
                yx1Var.T7();
                yx1Var.V7();
                yx1Var.J5();
                yx1Var.L5();
                break;
            case 20:
                yx1Var.gb = false;
                yx1Var.qd();
                break;
            case 21:
                yx1Var.H0.Q.clear();
                gw1 gw1Var = yx1Var.H0;
                gw1Var.P = false;
                gw1Var.J(true);
                yx1Var.Dc(false);
                break;
            case 22:
                yx1Var.E6(false, true, 0.0f);
                break;
            case 23:
                c8[] c8VarArr = yx1Var.s9;
                if (c8VarArr != null && c8VarArr.length > 0 && (c8Var = c8VarArr[0]) != null) {
                    c8Var.requestFocus();
                    yx1Var.s9[0].performAccessibilityAction(64, null);
                    yx1Var.s9[0].sendAccessibilityEvent(8);
                    break;
                }
                break;
            case 24:
                yx1Var.S5(true);
                ax2.v(null, 2131743416, d61.b0(yx1Var), R.raw.chats_infotip, 36);
                break;
            case 25:
                yx1Var.H0.Q.clear();
                gw1 gw1Var2 = yx1Var.H0;
                gw1Var2.P = false;
                gw1Var2.J(true);
                yx1Var.Dc(false);
                break;
            case 26:
                yx1Var.xd = 0;
                yx1Var.yd = false;
                yx1Var.E0.n1();
                break;
            case 27:
                ou1 ou1Var = yx1Var.k3;
                if ((ou1Var == null || ou1Var.getVisibility() != 0) && (ws5Var = yx1Var.P1) != null) {
                    ws5Var.y();
                    break;
                }
                break;
            case 28:
                yx1Var.C5();
                break;
            default:
                yx1Var.ud(0, yx1Var.l6 != 0 && SystemClock.elapsedRealtime() >= yx1Var.l6 + 150);
                break;
        }
    }
}
