// default package

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ld8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef8 b;

    public /* synthetic */ ld8(ef8 ef8Var, byte b) {
        this.a = b;
        this.b = ef8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = false;
        ef8 ef8Var = this.b;
        switch (b) {
            case 0:
                ef8Var.b0(true);
                break;
            case 1:
                ef8Var.R0(false);
                lj7.e1().edit().putInt("taptostorysoundhint", lj7.e1().getInt("taptostorysoundhint", 0) + 1).apply();
                break;
            case 2:
                ef8Var.K1.setVisibility(8);
                break;
            case 3:
                if (!ef8Var.k0.H0) {
                    ef8Var.a3 = null;
                    if (ef8Var.i0 == null) {
                        um5 um5Var = new um5(ef8Var.getContext(), 3);
                        um5Var.o(1.0f, -22.0f);
                        ef8Var.i0 = um5Var;
                        um5Var.i(hp2.o(hp2.f(0.13f, -16777216, -1), rv7.O3));
                        um5 um5Var2 = ef8Var.i0;
                        um5Var2.V = false;
                        um5Var2.u(hi6.M0(2131746041, null));
                        ef8Var.i0.setPadding(bm.M(8.0f), 0, bm.M(8.0f), bm.M(1.0f));
                        ef8Var.D0.addView(ef8Var.i0, h3f.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, ef8Var.Y1 ? 0.0f : 56.0f));
                    }
                    ef8Var.i0.w();
                    goa.G(true);
                    break;
                }
                break;
            case 4:
                ef8Var.E0();
                break;
            case 5:
                ((emb) ef8Var.r1).b(true);
                break;
            case 6:
                ef8Var.B0();
                break;
            case 7:
                ef8Var.l3 = 0L;
                xd8 xd8Var = ef8Var.C1;
                if (xd8Var != null) {
                    xd8Var.Q(true);
                    ef8Var.C1.H2();
                    ef8Var.b0(true);
                    break;
                }
                break;
            case 8:
                Activity X = bm.X(ef8Var.getContext());
                if (X != null) {
                    g28 g28Var = new g28(ef8Var, X, (byte) 19);
                    nmb nmbVar = ((emb) ef8Var.r1).d;
                    mmb mmbVar = nmbVar.A0;
                    if (mmbVar != null) {
                        z = mmbVar.release(g28Var);
                        nmbVar.A0 = null;
                    }
                    if (!z) {
                        bm.g3(g28Var, 80L);
                        break;
                    }
                }
                break;
            case 9:
                nmb nmbVar2 = ((emb) ef8Var.r1).d;
                nmbVar2.i1 = false;
                nmbVar2.U();
                break;
            case 10:
                ef8Var.y0(null);
                break;
            case 11:
                nmb nmbVar3 = ef8Var.k0;
                if (nmbVar3 != null) {
                    nmbVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    break;
                }
                break;
            default:
                ef8Var.u3 = true;
                ef8Var.setActive(false);
                break;
        }
    }
}
