// default package

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lk8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fm8 b;

    public /* synthetic */ lk8(fm8 fm8Var, byte b) {
        this.a = b;
        this.b = fm8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = false;
        byte b2 = 1;
        fm8 fm8Var = this.b;
        switch (b) {
            case 0:
                fm8Var.b0(true);
                break;
            case 1:
                fm8Var.R0(false);
                wp7.g1().edit().putInt("taptostorysoundhint", wp7.g1().getInt("taptostorysoundhint", 0) + 1).apply();
                break;
            case 2:
                fm8Var.N1.setVisibility(8);
                break;
            case 3:
                if (!fm8Var.n0.K0) {
                    fm8Var.d3 = null;
                    if (fm8Var.l0 == null) {
                        ls5 ls5Var = new ls5(fm8Var.getContext(), 3);
                        ls5Var.p(1.0f, -22.0f);
                        fm8Var.l0 = ls5Var;
                        ls5Var.i(fr2.p(fr2.f(0.13f, -16777216, -1), q28.P3));
                        ls5 ls5Var2 = fm8Var.l0;
                        ls5Var2.b0 = false;
                        ls5Var2.v(oo6.M0(2131745963, null));
                        fm8Var.l0.setPadding(an.M(8.0f), 0, an.M(8.0f), an.M(1.0f));
                        fm8Var.G0.addView(fm8Var.l0, hyg.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, fm8Var.b2 ? 0.0f : 56.0f));
                    }
                    fm8Var.l0.y();
                    pwa.I(true);
                    break;
                }
                break;
            case 4:
                fm8Var.E0();
                break;
            case 5:
                ((xub) fm8Var.u1).b(true);
                break;
            case 6:
                fm8Var.B0();
                break;
            case 7:
                fm8Var.o3 = 0L;
                yk8 yk8Var = fm8Var.F1;
                if (yk8Var != null) {
                    yk8Var.R(true);
                    fm8Var.F1.Q2();
                    fm8Var.b0(true);
                    break;
                }
                break;
            case 8:
                Activity X = an.X(fm8Var.getContext());
                if (X != null) {
                    qk8 qk8Var = new qk8(fm8Var, X, b2);
                    gvb gvbVar = ((xub) fm8Var.u1).d;
                    fvb fvbVar = gvbVar.D0;
                    if (fvbVar != null) {
                        z = fvbVar.release(qk8Var);
                        gvbVar.D0 = null;
                    }
                    if (!z) {
                        an.i3(qk8Var, 80L);
                        break;
                    }
                }
                break;
            case 9:
                gvb gvbVar2 = ((xub) fm8Var.u1).d;
                gvbVar2.l1 = false;
                gvbVar2.U();
                break;
            case 10:
                fm8Var.y0(null);
                break;
            case 11:
                gvb gvbVar3 = fm8Var.n0;
                if (gvbVar3 != null) {
                    gvbVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    break;
                }
                break;
            default:
                fm8Var.x3 = true;
                fm8Var.setActive(false);
                break;
        }
    }
}
