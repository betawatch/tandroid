// default package

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x88 b;

    public /* synthetic */ c78(x88 x88Var, byte b) {
        this.a = b;
        this.b = x88Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = false;
        byte b2 = 1;
        x88 x88Var = this.b;
        switch (b) {
            case 0:
                x88Var.h0(true);
                break;
            case 1:
                x88Var.X0(false);
                ye7.f1().edit().putInt("taptostorysoundhint", ye7.f1().getInt("taptostorysoundhint", 0) + 1).apply();
                break;
            case 2:
                x88Var.Z1.setVisibility(8);
                break;
            case 3:
                if (!x88Var.z0.H0) {
                    x88Var.p3 = null;
                    if (x88Var.x0 == null) {
                        ei5 ei5Var = new ei5(x88Var.getContext(), 3);
                        ei5Var.o(1.0f, -22.0f);
                        x88Var.x0 = ei5Var;
                        ei5Var.i(co2.p(co2.f(0.13f, -16777216, -1), op7.O3));
                        ei5 ei5Var2 = x88Var.x0;
                        ei5Var2.V = false;
                        ei5Var2.u(nd6.M0(2131746094, null));
                        x88Var.x0.setPadding(hm.L(8.0f), 0, hm.L(8.0f), hm.L(1.0f));
                        x88Var.S0.addView(x88Var.x0, dve.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, x88Var.n2 ? 0.0f : 56.0f));
                    }
                    x88Var.x0.w();
                    rha.G(true);
                    break;
                }
                break;
            case 4:
                x88Var.K0();
                break;
            case 5:
                ((cfb) x88Var.G1).b(true);
                break;
            case 6:
                x88Var.H0();
                break;
            case 7:
                x88Var.A3 = 0L;
                p78 p78Var = x88Var.R1;
                if (p78Var != null) {
                    p78Var.P(true);
                    x88Var.R1.O2();
                    x88Var.h0(true);
                    break;
                }
                break;
            case 8:
                Activity W = hm.W(x88Var.getContext());
                if (W != null) {
                    h78 h78Var = new h78(x88Var, W, b2);
                    lfb lfbVar = ((cfb) x88Var.G1).d;
                    kfb kfbVar = lfbVar.A0;
                    if (kfbVar != null) {
                        z = kfbVar.release(h78Var);
                        lfbVar.A0 = null;
                    }
                    if (!z) {
                        hm.d3(h78Var, 80L);
                        break;
                    }
                }
                break;
            case 9:
                lfb lfbVar2 = ((cfb) x88Var.G1).d;
                lfbVar2.i1 = false;
                lfbVar2.U();
                break;
            case 10:
                x88Var.E0(null);
                break;
            case 11:
                lfb lfbVar3 = x88Var.z0;
                if (lfbVar3 != null) {
                    lfbVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    break;
                }
                break;
            default:
                x88Var.J3 = true;
                x88Var.setActive(false);
                break;
        }
    }
}
