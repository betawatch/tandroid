// default package

import android.os.SystemClock;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class fq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx1 b;

    public /* synthetic */ fq1(wx1 wx1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c8 c8Var;
        ss5 ss5Var;
        byte b = this.a;
        byte b2 = 8;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                wx1Var.Ya = null;
                wx1Var.Xa = -1;
                View view = wx1Var.fragmentView;
                if (view != null) {
                    view.requestLayout();
                    break;
                }
                break;
            case 1:
                wx1Var.getClass();
                ef efVar = new ef(3, wx1Var.Ma, wx1Var.getParentActivity());
                wx1Var.yc = efVar;
                efVar.setOnShowListener(new ro1(wx1Var, (byte) 1));
                wx1Var.yc.setOnCancelListener(wx1Var.Ua);
                wx1Var.yc.r(500L);
                break;
            case 2:
                wx1Var.H9();
                break;
            case 3:
                wx1Var.C1.d(true);
                break;
            case 4:
                wx1Var.cd(false);
                break;
            case 5:
                wx1Var.f5();
                break;
            case 6:
                wx1Var.c6 = null;
                wx1Var.K6();
                break;
            case 7:
                wx1Var.c6 = null;
                wx1Var.K6();
                break;
            case 8:
                wx1Var.a = (wx1Var.a + 1) % 3;
                break;
            case 9:
                wx1Var.b = !wx1Var.b;
                break;
            case 10:
                wx1Var.Uc(true);
                wx1Var.Nd(true);
                b61.z(wx1Var, 4, 0, wx1Var.Ma).j();
                break;
            case 11:
                wx1Var.oc = null;
                break;
            case 12:
                ju1 ju1Var = wx1Var.e0;
                if (ju1Var != null && wx1Var.Vd != null) {
                    boolean Z0 = ju1Var.Z0();
                    ju1 ju1Var2 = wx1Var.e0;
                    if (!Z0) {
                        ju1Var2.M1(false, false, false);
                        wx1Var.e0.n2();
                        ((ep0) wx1Var.Vd.b.c).a(true, true);
                        break;
                    } else {
                        ju1Var2.Q0(false);
                        cn.I3(wx1Var.Vd.a);
                        ((ep0) wx1Var.Vd.b.c).a(false, true);
                        break;
                    }
                }
                break;
            case 13:
                wx1Var.Ra();
                break;
            case 14:
                wx1Var.S5(true);
                break;
            case 15:
                wx1Var.S5(true);
                break;
            case 16:
                wx1Var.S5(false);
                a19 a19Var = new a19((e) wx1Var, 24, true);
                a19Var.q0 = false;
                a19Var.J0 = new io1(wx1Var, b2);
                a19Var.show();
                break;
            case 17:
                wx1Var.E6(false, true, 0.0f);
                break;
            case 18:
                wx1Var.E6(false, true, 0.0f);
                break;
            case 19:
                wx1Var.T7();
                wx1Var.V7();
                wx1Var.J5();
                wx1Var.L5();
                break;
            case 20:
                wx1Var.gb = false;
                wx1Var.rd();
                break;
            case 21:
                wx1Var.H0.Q.clear();
                ew1 ew1Var = wx1Var.H0;
                ew1Var.P = false;
                ew1Var.J(true);
                wx1Var.Ec(false);
                break;
            case 22:
                wx1Var.E6(false, true, 0.0f);
                break;
            case 23:
                c8[] c8VarArr = wx1Var.s9;
                if (c8VarArr != null && c8VarArr.length > 0 && (c8Var = c8VarArr[0]) != null) {
                    c8Var.requestFocus();
                    wx1Var.s9[0].performAccessibilityAction(64, null);
                    wx1Var.s9[0].sendAccessibilityEvent(8);
                    break;
                }
                break;
            case 24:
                wx1Var.S5(true);
                yw2.v(null, 2131743419, b61.b0(wx1Var), R.raw.chats_infotip, 36);
                break;
            case 25:
                wx1Var.H0.Q.clear();
                ew1 ew1Var2 = wx1Var.H0;
                ew1Var2.P = false;
                ew1Var2.J(true);
                wx1Var.Ec(false);
                break;
            case 26:
                wx1Var.xd = 0;
                wx1Var.yd = false;
                wx1Var.E0.n1();
                break;
            case 27:
                mu1 mu1Var = wx1Var.k3;
                if ((mu1Var == null || mu1Var.getVisibility() != 0) && (ss5Var = wx1Var.P1) != null) {
                    ss5Var.y();
                    break;
                }
                break;
            case 28:
                wx1Var.C5();
                break;
            default:
                wx1Var.vd(0, wx1Var.l6 != 0 && SystemClock.elapsedRealtime() >= wx1Var.l6 + 150);
                break;
        }
    }
}
