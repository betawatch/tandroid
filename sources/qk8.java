// default package

import android.app.Activity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class qk8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jm8 b;

    public /* synthetic */ qk8(jm8 jm8Var, byte b) {
        this.a = b;
        this.b = jm8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = false;
        byte b2 = 1;
        jm8 jm8Var = this.b;
        switch (b) {
            case 0:
                jm8Var.b0(true);
                break;
            case 1:
                jm8Var.R0(false);
                cq7.g1().edit().putInt("taptostorysoundhint", cq7.g1().getInt("taptostorysoundhint", 0) + 1).apply();
                break;
            case 2:
                jm8Var.N1.setVisibility(8);
                break;
            case 3:
                if (!jm8Var.n0.K0) {
                    jm8Var.d3 = null;
                    if (jm8Var.l0 == null) {
                        ss5 ss5Var = new ss5(jm8Var.getContext(), 3);
                        ss5Var.p(1.0f, -22.0f);
                        jm8Var.l0 = ss5Var;
                        ss5Var.i(mr2.p(mr2.f(0.13f, -16777216, -1), v28.P3));
                        ss5 ss5Var2 = jm8Var.l0;
                        ss5Var2.b0 = false;
                        ss5Var2.v(uo6.M0(2131745963, null));
                        jm8Var.l0.setPadding(cn.M(8.0f), 0, cn.M(8.0f), cn.M(1.0f));
                        jm8Var.G0.addView(jm8Var.l0, eff.d(-1, -2.0f, 85, 0.0f, 0.0f, 0.0f, jm8Var.b2 ? 0.0f : 56.0f));
                    }
                    jm8Var.l0.y();
                    xwa.I(true);
                    break;
                }
                break;
            case 4:
                jm8Var.E0();
                break;
            case 5:
                ((evb) jm8Var.u1).b(true);
                break;
            case 6:
                jm8Var.B0();
                break;
            case 7:
                jm8Var.o3 = 0L;
                dl8 dl8Var = jm8Var.F1;
                if (dl8Var != null) {
                    dl8Var.R(true);
                    jm8Var.F1.R2();
                    jm8Var.b0(true);
                    break;
                }
                break;
            case 8:
                Activity X = cn.X(jm8Var.getContext());
                if (X != null) {
                    vk8 vk8Var = new vk8(jm8Var, X, b2);
                    nvb nvbVar = ((evb) jm8Var.u1).d;
                    mvb mvbVar = nvbVar.D0;
                    if (mvbVar != null) {
                        z = mvbVar.release(vk8Var);
                        nvbVar.D0 = null;
                    }
                    if (!z) {
                        cn.h3(vk8Var, 80L);
                        break;
                    }
                }
                break;
            case 9:
                nvb nvbVar2 = ((evb) jm8Var.u1).d;
                nvbVar2.l1 = false;
                nvbVar2.U();
                break;
            case 10:
                jm8Var.y0(null);
                break;
            case 11:
                nvb nvbVar3 = jm8Var.n0;
                if (nvbVar3 != null) {
                    nvbVar3.L(new PremiumPreviewFragment(0, "noncontacts"));
                    break;
                }
                break;
            default:
                jm8Var.x3 = true;
                jm8Var.setActive(false);
                break;
        }
    }
}
