// default package

import android.os.SystemClock;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class go1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;

    public /* synthetic */ go1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a8 a8Var;
        ei5 ei5Var;
        byte b = this.a;
        byte b2 = 8;
        byte b3 = 4;
        byte b4 = 3;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.Qc(false);
                break;
            case 1:
                zv1Var.Z4();
                break;
            case 2:
                zv1Var.a = (zv1Var.a + 1) % 3;
                break;
            case 3:
                zv1Var.b = !zv1Var.b;
                break;
            case 4:
                zv1Var.Y5 = null;
                zv1Var.D6();
                break;
            case 5:
                zv1Var.Y5 = null;
                zv1Var.D6();
                break;
            case 6:
                zv1Var.getClass();
                ie ieVar = new ie(3, zv1Var.Ca, zv1Var.getParentActivity());
                zv1Var.hc = ieVar;
                ieVar.setOnShowListener(new rm1(zv1Var, (byte) 1));
                zv1Var.hc.setOnCancelListener(zv1Var.Ka);
                zv1Var.hc.q(500L);
                break;
            case 7:
                zv1Var.finishFragment();
                break;
            case 8:
                zv1Var.Ic(true);
                zv1Var.zd(true);
                d41.z(zv1Var, 4, 0, zv1Var.Ca).j();
                break;
            case 9:
                zv1Var.Xb = null;
                break;
            case 10:
                ns1 ns1Var = zv1Var.a0;
                if (ns1Var != null && zv1Var.Bd != null) {
                    boolean V0 = ns1Var.V0();
                    ns1 ns1Var2 = zv1Var.a0;
                    if (!V0) {
                        ns1Var2.I1(false, false, false);
                        zv1Var.a0.j2();
                        ((fn0) zv1Var.Bd.b.b).a(true, true);
                        break;
                    } else {
                        ns1Var2.N0(false);
                        hm.E3(zv1Var.Bd.a);
                        ((fn0) zv1Var.Bd.b.b).a(false, true);
                        break;
                    }
                }
                break;
            case 11:
                zv1Var.Ka();
                break;
            case 12:
                zv1Var.M5(true);
                break;
            case 13:
                zv1Var.M5(true);
                break;
            case 14:
                zv1Var.M5(false);
                jn8 jn8Var = new jn8((e) zv1Var, 24, true);
                jn8Var.p0 = false;
                jn8Var.I0 = new km1(zv1Var, b2);
                jn8Var.show();
                break;
            case 15:
                zv1Var.y6(false, true, 0.0f);
                break;
            case 16:
                a8[] a8VarArr = zv1Var.l9;
                if (a8VarArr != null && a8VarArr.length > 0 && (a8Var = a8VarArr[0]) != null) {
                    a8Var.requestFocus();
                    zv1Var.l9[0].performAccessibilityAction(64, null);
                    zv1Var.l9[0].sendAccessibilityEvent(8);
                    break;
                }
                break;
            case 17:
                zv1Var.O7();
                zv1Var.Q7();
                zv1Var.D5();
                zv1Var.F5();
                break;
            case 18:
                zv1Var.D0.N.clear();
                iu1 iu1Var = zv1Var.D0;
                iu1Var.M = false;
                iu1Var.J(true);
                zv1Var.tc(false);
                break;
            case 19:
                zv1Var.y6(false, true, 0.0f);
                break;
            case 20:
                zv1Var.y6(false, true, 0.0f);
                break;
            case 21:
                zv1Var.M5(true);
                ht2.v(null, 2131743593, d41.b0(zv1Var), R.raw.chats_infotip, 36);
                break;
            case 22:
                zv1Var.D0.N.clear();
                iu1 iu1Var2 = zv1Var.D0;
                iu1Var2.M = false;
                iu1Var2.J(true);
                zv1Var.tc(false);
                break;
            case 23:
                zv1Var.gd = 0;
                zv1Var.hd = false;
                zv1Var.A0.j1();
                break;
            case 24:
                zv1Var.Wa = false;
                zv1Var.dd();
                break;
            case 25:
                qs1 qs1Var = zv1Var.g3;
                if ((qs1Var == null || qs1Var.getVisibility() != 0) && (ei5Var = zv1Var.L1) != null) {
                    ei5Var.w();
                    break;
                }
                break;
            case 26:
                zv1Var.w5();
                break;
            case 27:
                zv1Var.hd(0, zv1Var.h6 != 0 && SystemClock.elapsedRealtime() >= zv1Var.h6 + 150);
                break;
            case 28:
                zv1Var.d6 = null;
                if (zv1Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var.Ca, zv1Var.getParentActivity());
                    boolean T = de2.T(zv1Var.e);
                    ie ieVar2 = alertDialog$Builder.a;
                    if (!T || zv1Var.e.megagroup) {
                        ieVar2.U = nd6.M0(2131748805, null);
                        ieVar2.S = nd6.M0(2131748804, null);
                    } else {
                        ieVar2.U = nd6.M0(2131748807, null);
                        ieVar2.S = nd6.M0(2131748806, null);
                    }
                    alertDialog$Builder.j(nd6.M0(2131748803, null), new up1(zv1Var, b4));
                    alertDialog$Builder.g(nd6.M0(2131752538, null), new up1(zv1Var, b3));
                    zv1Var.showDialog(ieVar2);
                    break;
                }
                break;
            default:
                zv1Var.k5();
                break;
        }
    }
}
