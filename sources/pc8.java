// default package

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ie8 b;

    public /* synthetic */ pc8(ie8 ie8Var, byte b) {
        this.a = b;
        this.b = ie8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = false;
        ie8 ie8Var = this.b;
        switch (b) {
            case 0:
                ie8Var.b0(true);
                break;
            case 1:
                ie8Var.R0(false);
                xi7.e1().edit().putInt("taptostorysoundhint", xi7.e1().getInt("taptostorysoundhint", 0) + 1).apply();
                break;
            case 2:
                ie8Var.J1.setVisibility(8);
                break;
            case 3:
                if (!ie8Var.j0.H0) {
                    ie8Var.Z2 = null;
                    if (ie8Var.h0 == null) {
                        yl5 yl5Var = new yl5(ie8Var.getContext(), 3);
                        yl5Var.o(1.0f, -22.0f);
                        ie8Var.h0 = yl5Var;
                        yl5Var.i(vo2.o(vo2.f(0.13f, -16777216, -1), dv7.O3));
                        yl5 yl5Var2 = ie8Var.h0;
                        yl5Var2.V = false;
                        yl5Var2.u(kh6.M0(2131746065, null));
                        ie8Var.h0.setPadding(bm.M(8.0f), 0, bm.M(8.0f), bm.M(1.0f));
                        ie8Var.C0.addView(ie8Var.h0, k1f.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, ie8Var.X1 ? 0.0f : 56.0f));
                    }
                    ie8Var.h0.w();
                    bna.G(true);
                    break;
                }
                break;
            case 4:
                ie8Var.E0();
                break;
            case 5:
                ((qkb) ie8Var.q1).b(true);
                break;
            case 6:
                ie8Var.B0();
                break;
            case 7:
                ie8Var.k3 = 0L;
                bd8 bd8Var = ie8Var.B1;
                if (bd8Var != null) {
                    bd8Var.Q(true);
                    ie8Var.B1.H2();
                    ie8Var.b0(true);
                    break;
                }
                break;
            case 8:
                Activity X = bm.X(ie8Var.getContext());
                if (X != null) {
                    y38 y38Var = new y38(ie8Var, X, (byte) 18);
                    zkb zkbVar = ((qkb) ie8Var.q1).d;
                    ykb ykbVar = zkbVar.A0;
                    if (ykbVar != null) {
                        z = ykbVar.release(y38Var);
                        zkbVar.A0 = null;
                    }
                    if (!z) {
                        bm.g3(y38Var, 80L);
                        break;
                    }
                }
                break;
            case 9:
                zkb zkbVar2 = ((qkb) ie8Var.q1).d;
                zkbVar2.i1 = false;
                zkbVar2.U();
                break;
            case 10:
                ie8Var.y0(null);
                break;
            case 11:
                zkb zkbVar3 = ie8Var.j0;
                if (zkbVar3 != null) {
                    zkbVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    break;
                }
                break;
            default:
                ie8Var.t3 = true;
                ie8Var.setActive(false);
                break;
        }
    }
}
