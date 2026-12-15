// default package

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class id8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bf8 b;

    public /* synthetic */ id8(bf8 bf8Var, byte b) {
        this.a = b;
        this.b = bf8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = false;
        bf8 bf8Var = this.b;
        switch (b) {
            case 0:
                bf8Var.b0(true);
                break;
            case 1:
                bf8Var.R0(false);
                ij7.e1().edit().putInt("taptostorysoundhint", ij7.e1().getInt("taptostorysoundhint", 0) + 1).apply();
                break;
            case 2:
                bf8Var.K1.setVisibility(8);
                break;
            case 3:
                if (!bf8Var.k0.H0) {
                    bf8Var.a3 = null;
                    if (bf8Var.i0 == null) {
                        sm5 sm5Var = new sm5(bf8Var.getContext(), 3);
                        sm5Var.o(1.0f, -22.0f);
                        bf8Var.i0 = sm5Var;
                        sm5Var.i(hp2.o(hp2.f(0.13f, -16777216, -1), ov7.O3));
                        sm5 sm5Var2 = bf8Var.i0;
                        sm5Var2.V = false;
                        sm5Var2.u(fi6.M0(2131746041, null));
                        bf8Var.i0.setPadding(bm.M(8.0f), 0, bm.M(8.0f), bm.M(1.0f));
                        bf8Var.D0.addView(bf8Var.i0, x2f.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, bf8Var.Y1 ? 0.0f : 56.0f));
                    }
                    bf8Var.i0.w();
                    doa.G(true);
                    break;
                }
                break;
            case 4:
                bf8Var.E0();
                break;
            case 5:
                ((xlb) bf8Var.r1).b(true);
                break;
            case 6:
                bf8Var.B0();
                break;
            case 7:
                bf8Var.l3 = 0L;
                ud8 ud8Var = bf8Var.C1;
                if (ud8Var != null) {
                    ud8Var.Q(true);
                    bf8Var.C1.H2();
                    bf8Var.b0(true);
                    break;
                }
                break;
            case 8:
                Activity X = bm.X(bf8Var.getContext());
                if (X != null) {
                    p48 p48Var = new p48(bf8Var, X, (byte) 18);
                    gmb gmbVar = ((xlb) bf8Var.r1).d;
                    fmb fmbVar = gmbVar.A0;
                    if (fmbVar != null) {
                        z = fmbVar.release(p48Var);
                        gmbVar.A0 = null;
                    }
                    if (!z) {
                        bm.g3(p48Var, 80L);
                        break;
                    }
                }
                break;
            case 9:
                gmb gmbVar2 = ((xlb) bf8Var.r1).d;
                gmbVar2.i1 = false;
                gmbVar2.U();
                break;
            case 10:
                bf8Var.y0(null);
                break;
            case 11:
                gmb gmbVar3 = bf8Var.k0;
                if (gmbVar3 != null) {
                    gmbVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    break;
                }
                break;
            default:
                bf8Var.u3 = true;
                bf8Var.setActive(false);
                break;
        }
    }
}
