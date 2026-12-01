// default package

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class d98 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xa8 b;

    public /* synthetic */ d98(xa8 xa8Var, byte b) {
        this.a = b;
        this.b = xa8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = false;
        xa8 xa8Var = this.b;
        switch (b) {
            case 0:
                xa8Var.h0(true);
                break;
            case 1:
                xa8Var.X0(false);
                fg7.e1().edit().putInt("taptostorysoundhint", fg7.e1().getInt("taptostorysoundhint", 0) + 1).apply();
                break;
            case 2:
                xa8Var.Z1.setVisibility(8);
                break;
            case 3:
                if (!xa8Var.z0.H0) {
                    xa8Var.p3 = null;
                    if (xa8Var.x0 == null) {
                        lj5 lj5Var = new lj5(xa8Var.getContext(), 3);
                        lj5Var.o(1.0f, -22.0f);
                        xa8Var.x0 = lj5Var;
                        lj5Var.i(yn2.o(yn2.f(0.13f, -16777216, -1), nr7.O3));
                        lj5 lj5Var2 = xa8Var.x0;
                        lj5Var2.V = false;
                        lj5Var2.u(ve6.M0(2131746118, null));
                        xa8Var.x0.setPadding(gl.M(8.0f), 0, gl.M(8.0f), gl.M(1.0f));
                        xa8Var.S0.addView(xa8Var.x0, uxe.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, xa8Var.n2 ? 0.0f : 56.0f));
                    }
                    xa8Var.x0.w();
                    vja.G(true);
                    break;
                }
                break;
            case 4:
                xa8Var.K0();
                break;
            case 5:
                ((ehb) xa8Var.G1).b(true);
                break;
            case 6:
                xa8Var.H0();
                break;
            case 7:
                xa8Var.A3 = 0L;
                p98 p98Var = xa8Var.R1;
                if (p98Var != null) {
                    p98Var.Q(true);
                    xa8Var.R1.J2();
                    xa8Var.h0(true);
                    break;
                }
                break;
            case 8:
                Activity X = gl.X(xa8Var.getContext());
                if (X != null) {
                    l68 l68Var = new l68(xa8Var, X, (byte) 4);
                    nhb nhbVar = ((ehb) xa8Var.G1).d;
                    mhb mhbVar = nhbVar.A0;
                    if (mhbVar != null) {
                        z = mhbVar.release(l68Var);
                        nhbVar.A0 = null;
                    }
                    if (!z) {
                        gl.e3(l68Var, 80L);
                        break;
                    }
                }
                break;
            case 9:
                nhb nhbVar2 = ((ehb) xa8Var.G1).d;
                nhbVar2.i1 = false;
                nhbVar2.U();
                break;
            case 10:
                xa8Var.E0(null);
                break;
            case 11:
                nhb nhbVar3 = xa8Var.z0;
                if (nhbVar3 != null) {
                    nhbVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    break;
                }
                break;
            default:
                xa8Var.J3 = true;
                xa8Var.setActive(false);
                break;
        }
    }
}
