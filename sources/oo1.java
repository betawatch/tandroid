// default package

import android.os.SystemClock;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;

    public /* synthetic */ oo1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c8 c8Var;
        um5 um5Var;
        byte b = this.a;
        byte b2 = 8;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.getClass();
                de deVar = new de(3, gw1Var.Ga, gw1Var.getParentActivity());
                gw1Var.qc = deVar;
                deVar.setOnShowListener(new an1(gw1Var, (byte) 1));
                gw1Var.qc.setOnCancelListener(gw1Var.Oa);
                gw1Var.qc.r(500L);
                break;
            case 1:
                gw1Var.w9();
                break;
            case 2:
                gw1Var.y1.d(true);
                break;
            case 3:
                gw1Var.Y4();
                break;
            case 4:
                gw1Var.Y5 = null;
                gw1Var.C6();
                break;
            case 5:
                gw1Var.Y5 = null;
                gw1Var.C6();
                break;
            case 6:
                gw1Var.Oc(false);
                break;
            case 7:
                gw1Var.a = (gw1Var.a + 1) % 3;
                break;
            case 8:
                gw1Var.b = !gw1Var.b;
                break;
            case 9:
                gw1Var.Gc(true);
                gw1Var.zd(true);
                m41.z(gw1Var, 4, 0, gw1Var.Ga).j();
                break;
            case 10:
                gw1Var.ic = null;
                break;
            case 11:
                ws1 ws1Var = gw1Var.a0;
                if (ws1Var != null && gw1Var.Nd != null) {
                    boolean T0 = ws1Var.T0();
                    ws1 ws1Var2 = gw1Var.a0;
                    if (!T0) {
                        ws1Var2.F1(false, false, false);
                        gw1Var.a0.g2();
                        ((on0) gw1Var.Nd.b.b).a(true, true);
                        break;
                    } else {
                        ws1Var2.M0(false);
                        bm.H3(gw1Var.Nd.a);
                        ((on0) gw1Var.Nd.b.b).a(false, true);
                        break;
                    }
                }
                break;
            case 12:
                gw1Var.Ga();
                break;
            case 13:
                gw1Var.L5(true);
                break;
            case 14:
                gw1Var.L5(true);
                break;
            case 15:
                gw1Var.L5(false);
                rt8 rt8Var = new rt8((e) gw1Var, 24, true);
                rt8Var.n0 = false;
                rt8Var.G0 = new rm1(gw1Var, b2);
                rt8Var.show();
                break;
            case 16:
                gw1Var.x6(false, true, 0.0f);
                break;
            case 17:
                gw1Var.x6(false, true, 0.0f);
                break;
            case 18:
                gw1Var.D0.N.clear();
                pu1 pu1Var = gw1Var.D0;
                pu1Var.M = false;
                pu1Var.J(true);
                gw1Var.rc(false);
                break;
            case 19:
                gw1Var.x6(false, true, 0.0f);
                break;
            case 20:
                gw1Var.K7();
                gw1Var.M7();
                gw1Var.C5();
                gw1Var.E5();
                break;
            case 21:
                gw1Var.ab = false;
                gw1Var.dd();
                break;
            case 22:
                c8[] c8VarArr = gw1Var.m9;
                if (c8VarArr != null && c8VarArr.length > 0 && (c8Var = c8VarArr[0]) != null) {
                    c8Var.requestFocus();
                    gw1Var.m9[0].performAccessibilityAction(64, null);
                    gw1Var.m9[0].sendAccessibilityEvent(8);
                    break;
                }
                break;
            case 23:
                gw1Var.L5(true);
                zu2.u(null, 2131743528, m41.b0(gw1Var), R.raw.chats_infotip, 36);
                break;
            case 24:
                gw1Var.D0.N.clear();
                pu1 pu1Var2 = gw1Var.D0;
                pu1Var2.M = false;
                pu1Var2.J(true);
                gw1Var.rc(false);
                break;
            case 25:
                gw1Var.pd = 0;
                gw1Var.qd = false;
                gw1Var.A0.m1();
                break;
            case 26:
                zs1 zs1Var = gw1Var.g3;
                if ((zs1Var == null || zs1Var.getVisibility() != 0) && (um5Var = gw1Var.L1) != null) {
                    um5Var.w();
                    break;
                }
                break;
            case 27:
                gw1Var.v5();
                break;
            case 28:
                gw1Var.hd(0, gw1Var.h6 != 0 && SystemClock.elapsedRealtime() >= gw1Var.h6 + 150);
                break;
            default:
                gw1Var.d6 = null;
                if (gw1Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gw1Var.Ga, gw1Var.getParentActivity());
                    boolean T = bf2.T(gw1Var.e);
                    de deVar2 = alertDialog$Builder.a;
                    if (!T || gw1Var.e.megagroup) {
                        deVar2.U = hi6.M0(2131748804, null);
                        deVar2.S = hi6.M0(2131748803, null);
                    } else {
                        deVar2.U = hi6.M0(2131748806, null);
                        deVar2.S = hi6.M0(2131748805, null);
                    }
                    alertDialog$Builder.j(hi6.M0(2131748802, null), new om1(gw1Var, (byte) 5));
                    alertDialog$Builder.g(hi6.M0(2131752564, null), new om1(gw1Var, (byte) 6));
                    gw1Var.showDialog(deVar2);
                    break;
                }
                break;
        }
    }
}
