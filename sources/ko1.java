// default package

import android.os.SystemClock;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ko1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;

    public /* synthetic */ ko1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c8 c8Var;
        in5 in5Var;
        byte b = this.a;
        byte b2 = 8;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.Ua = null;
                zv1Var.Ta = -1;
                View view = zv1Var.fragmentView;
                if (view != null) {
                    view.requestLayout();
                    break;
                }
                break;
            case 1:
                zv1Var.getClass();
                de deVar = new de(3, zv1Var.Ia, zv1Var.getParentActivity());
                zv1Var.tc = deVar;
                deVar.setOnShowListener(new wm1(zv1Var, (byte) 1));
                zv1Var.tc.setOnCancelListener(zv1Var.Qa);
                zv1Var.tc.r(500L);
                break;
            case 2:
                zv1Var.y9();
                break;
            case 3:
                zv1Var.z1.d(true);
                break;
            case 4:
                zv1Var.Sc(false);
                break;
            case 5:
                zv1Var.Y4();
                break;
            case 6:
                zv1Var.Z5 = null;
                zv1Var.C6();
                break;
            case 7:
                zv1Var.Z5 = null;
                zv1Var.C6();
                break;
            case 8:
                zv1Var.a = (zv1Var.a + 1) % 3;
                break;
            case 9:
                zv1Var.b = !zv1Var.b;
                break;
            case 10:
                zv1Var.Kc(true);
                zv1Var.Dd(true);
                j41.z(zv1Var, 4, 0, zv1Var.Ia).j();
                break;
            case 11:
                zv1Var.lc = null;
                break;
            case 12:
                ps1 ps1Var = zv1Var.b0;
                if (ps1Var != null && zv1Var.Qd != null) {
                    boolean U0 = ps1Var.U0();
                    ps1 ps1Var2 = zv1Var.b0;
                    if (!U0) {
                        ps1Var2.G1(false, false, false);
                        zv1Var.b0.h2();
                        ((mn0) zv1Var.Qd.b.b).a(true, true);
                        break;
                    } else {
                        ps1Var2.N0(false);
                        bm.I3(zv1Var.Qd.a);
                        ((mn0) zv1Var.Qd.b.b).a(false, true);
                        break;
                    }
                }
                break;
            case 13:
                zv1Var.Ia();
                break;
            case 14:
                zv1Var.L5(true);
                break;
            case 15:
                zv1Var.L5(true);
                break;
            case 16:
                zv1Var.L5(false);
                lv8 lv8Var = new lv8((e) zv1Var, 24, true);
                lv8Var.n0 = false;
                lv8Var.G0 = new nm1(zv1Var, b2);
                lv8Var.show();
                break;
            case 17:
                zv1Var.x6(false, true, 0.0f);
                break;
            case 18:
                zv1Var.x6(false, true, 0.0f);
                break;
            case 19:
                zv1Var.L7();
                zv1Var.N7();
                zv1Var.C5();
                zv1Var.E5();
                break;
            case 20:
                zv1Var.cb = false;
                zv1Var.hd();
                break;
            case 21:
                zv1Var.E0.N.clear();
                iu1 iu1Var = zv1Var.E0;
                iu1Var.M = false;
                iu1Var.J(true);
                zv1Var.uc(false);
                break;
            case 22:
                zv1Var.x6(false, true, 0.0f);
                break;
            case 23:
                c8[] c8VarArr = zv1Var.o9;
                if (c8VarArr != null && c8VarArr.length > 0 && (c8Var = c8VarArr[0]) != null) {
                    c8Var.requestFocus();
                    zv1Var.o9[0].performAccessibilityAction(64, null);
                    zv1Var.o9[0].sendAccessibilityEvent(8);
                    break;
                }
                break;
            case 24:
                zv1Var.L5(true);
                xu2.u(null, 2131743447, j41.b0(zv1Var), R.raw.chats_infotip, 36);
                break;
            case 25:
                zv1Var.E0.N.clear();
                iu1 iu1Var2 = zv1Var.E0;
                iu1Var2.M = false;
                iu1Var2.J(true);
                zv1Var.uc(false);
                break;
            case 26:
                zv1Var.sd = 0;
                zv1Var.td = false;
                zv1Var.B0.n1();
                break;
            case 27:
                ss1 ss1Var = zv1Var.h3;
                if ((ss1Var == null || ss1Var.getVisibility() != 0) && (in5Var = zv1Var.M1) != null) {
                    in5Var.x();
                    break;
                }
                break;
            case 28:
                zv1Var.v5();
                break;
            default:
                zv1Var.ld(0, zv1Var.i6 != 0 && SystemClock.elapsedRealtime() >= zv1Var.i6 + 150);
                break;
        }
    }
}
