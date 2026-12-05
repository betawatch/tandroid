// default package

import android.os.SystemClock;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ho1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;

    public /* synthetic */ ho1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b8 b8Var;
        ok5 ok5Var;
        byte b = this.a;
        byte b2 = 8;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.getClass();
                qd qdVar = new qd(3, bw1Var.Da, bw1Var.getParentActivity());
                bw1Var.nc = qdVar;
                qdVar.setOnShowListener(new tm1(bw1Var, (byte) 1));
                bw1Var.nc.setOnCancelListener(bw1Var.La);
                bw1Var.nc.q(500L);
                break;
            case 1:
                bw1Var.z9();
                break;
            case 2:
                bw1Var.y1.d(true);
                break;
            case 3:
                bw1Var.Z4();
                break;
            case 4:
                bw1Var.Y5 = null;
                bw1Var.D6();
                break;
            case 5:
                bw1Var.Y5 = null;
                bw1Var.D6();
                break;
            case 6:
                bw1Var.Pc(false);
                break;
            case 7:
                bw1Var.a = (bw1Var.a + 1) % 3;
                break;
            case 8:
                bw1Var.b = !bw1Var.b;
                break;
            case 9:
                bw1Var.Hc(true);
                bw1Var.zd(true);
                c41.z(bw1Var, 4, 0, bw1Var.Da).j();
                break;
            case 10:
                bw1Var.fc = null;
                break;
            case 11:
                ns1 ns1Var = bw1Var.a0;
                if (ns1Var != null && bw1Var.Kd != null) {
                    boolean T0 = ns1Var.T0();
                    ns1 ns1Var2 = bw1Var.a0;
                    if (!T0) {
                        ns1Var2.F1(false, false, false);
                        bw1Var.a0.g2();
                        ((dn0) bw1Var.Kd.b.b).a(true, true);
                        break;
                    } else {
                        ns1Var2.M0(false);
                        pl.G3(bw1Var.Kd.a);
                        ((dn0) bw1Var.Kd.b.b).a(false, true);
                        break;
                    }
                }
                break;
            case 12:
                bw1Var.Ja();
                break;
            case 13:
                bw1Var.M5(true);
                break;
            case 14:
                bw1Var.M5(true);
                break;
            case 15:
                bw1Var.M5(false);
                mr8 mr8Var = new mr8((e) bw1Var, 24, true);
                mr8Var.n0 = false;
                mr8Var.G0 = new km1(bw1Var, b2);
                mr8Var.show();
                break;
            case 16:
                bw1Var.y6(false, true, 0.0f);
                break;
            case 17:
                bw1Var.y6(false, true, 0.0f);
                break;
            case 18:
                bw1Var.D0.N.clear();
                ku1 ku1Var = bw1Var.D0;
                ku1Var.M = false;
                ku1Var.J(true);
                bw1Var.sc(false);
                break;
            case 19:
                bw1Var.y6(false, true, 0.0f);
                break;
            case 20:
                bw1Var.N7();
                bw1Var.P7();
                bw1Var.D5();
                bw1Var.F5();
                break;
            case 21:
                bw1Var.Xa = false;
                bw1Var.dd();
                break;
            case 22:
                b8[] b8VarArr = bw1Var.m9;
                if (b8VarArr != null && b8VarArr.length > 0 && (b8Var = b8VarArr[0]) != null) {
                    b8Var.requestFocus();
                    bw1Var.m9[0].performAccessibilityAction(64, null);
                    bw1Var.m9[0].sendAccessibilityEvent(8);
                    break;
                }
                break;
            case 23:
                bw1Var.M5(true);
                zt2.u(null, 2131743566, c41.b0(bw1Var), R.raw.chats_infotip, 36);
                break;
            case 24:
                bw1Var.D0.N.clear();
                ku1 ku1Var2 = bw1Var.D0;
                ku1Var2.M = false;
                ku1Var2.J(true);
                bw1Var.sc(false);
                break;
            case 25:
                bw1Var.md = 0;
                bw1Var.nd = false;
                bw1Var.A0.l1();
                break;
            case 26:
                qs1 qs1Var = bw1Var.g3;
                if ((qs1Var == null || qs1Var.getVisibility() != 0) && (ok5Var = bw1Var.L1) != null) {
                    ok5Var.w();
                    break;
                }
                break;
            case 27:
                bw1Var.w5();
                break;
            case 28:
                bw1Var.hd(0, bw1Var.h6 != 0 && SystemClock.elapsedRealtime() >= bw1Var.h6 + 150);
                break;
            default:
                bw1Var.d6 = null;
                if (bw1Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var.Da, bw1Var.getParentActivity());
                    boolean T = ne2.T(bw1Var.e);
                    qd qdVar2 = alertDialog$Builder.a;
                    if (!T || bw1Var.e.megagroup) {
                        qdVar2.U = ag6.M0(2131748829, null);
                        qdVar2.S = ag6.M0(2131748828, null);
                    } else {
                        qdVar2.U = ag6.M0(2131748831, null);
                        qdVar2.S = ag6.M0(2131748830, null);
                    }
                    alertDialog$Builder.j(ag6.M0(2131748827, null), new hm1(bw1Var, (byte) 5));
                    alertDialog$Builder.g(ag6.M0(2131752562, null), new hm1(bw1Var, (byte) 6));
                    bw1Var.showDialog(qdVar2);
                    break;
                }
                break;
        }
    }
}
