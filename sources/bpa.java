// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class bpa implements p2a {
    public final /* synthetic */ era a;

    public bpa(era eraVar) {
        this.a = eraVar;
    }

    @Override // p2a
    public final boolean L0(int i, View view) {
        TLRPC.UserFull userFull;
        TLRPC.ProfileTab profileTab;
        era eraVar = this.a;
        e eVar = eraVar.y1;
        if (eVar != null) {
            boolean p0 = eraVar.p0();
            if (era.a0(i, p0) != null) {
                if (p0) {
                    if (ve2.w(5, eVar.getMessagesController().M0(Long.valueOf(eraVar.g1.id)))) {
                        profileTab = eraVar.g1.main_tab;
                        if (profileTab != null || (i != era.b0(profileTab) && eraVar.X1 != i)) {
                            uz5 K = uz5.K(eVar, view);
                            K.Z(jwb.b0(am.M(24.0f), jwb.t0(eraVar.I1)));
                            K.b(R.drawable.tabs_reorder, jh6.M0(2131746280, null), new b94(this, p0, i, (byte) 4), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (eraVar.m1 == eVar.getUserConfig().e() && (userFull = eraVar.h1) != null) {
                    profileTab = userFull.main_tab;
                    if (profileTab != null) {
                    }
                    uz5 K2 = uz5.K(eVar, view);
                    K2.Z(jwb.b0(am.M(24.0f), jwb.t0(eraVar.I1)));
                    K2.b(R.drawable.tabs_reorder, jh6.M0(2131746280, null), new b94(this, p0, i, (byte) 4), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p2a
    public final void a(float f) {
        era eraVar = this.a;
        t7 t7Var = eraVar.q0;
        ypa[] ypaVarArr = eraVar.n0;
        if (f != 1.0f || ypaVarArr[1].getVisibility() == 0) {
            if (eraVar.k1) {
                ypaVarArr[0].setTranslationX((-f) * r4.getMeasuredWidth());
                ypaVarArr[1].setTranslationX(ypaVarArr[0].getMeasuredWidth() - (ypaVarArr[0].getMeasuredWidth() * f));
            } else {
                ypaVarArr[0].setTranslationX(r4.getMeasuredWidth() * f);
                ypaVarArr[1].setTranslationX((ypaVarArr[0].getMeasuredWidth() * f) - ypaVarArr[0].getMeasuredWidth());
            }
            eraVar.X0(eraVar.getTabProgress());
            float W = eraVar.W(f);
            eraVar.s0 = W;
            eraVar.u0.setVisibility((W == 0.0f || !eraVar.r() || eraVar.n0()) ? 4 : 0);
            if (t7Var == null || eraVar.r()) {
                eraVar.r0 = eraVar.X(f);
                eraVar.Q1();
            } else {
                eraVar.setSearchItemVisibility(eraVar.w0() ? 8 : 4);
                eraVar.r0 = 0.0f;
            }
            eraVar.L1(false);
            if (f == 1.0f) {
                ypa ypaVar = ypaVarArr[0];
                ypaVarArr[0] = ypaVarArr[1];
                ypaVarArr[1] = ypaVar;
                ypaVar.setVisibility(8);
                if (t7Var != null && eraVar.A0 == 2) {
                    eraVar.setSearchItemVisibility(eraVar.w0() ? 8 : 4);
                }
                eraVar.A0 = (byte) 0;
                eraVar.u1();
            }
        }
    }

    @Override // p2a
    public final void c(int i, boolean z) {
        era eraVar = this.a;
        ypa[] ypaVarArr = eraVar.n0;
        if (ypaVarArr[0].F == i) {
            return;
        }
        doa doaVar = eraVar.c0;
        if (doaVar != null && i == 8) {
            doaVar.b.h(1.0f, 0);
        }
        ypa ypaVar = ypaVarArr[1];
        ypaVar.F = i;
        ypaVar.setVisibility(0);
        eraVar.j0();
        eraVar.E1(true);
        eraVar.k1 = z;
        eraVar.W0();
        eraVar.m(!eraVar.t0(i));
        eraVar.L1(true);
    }

    @Override // p2a
    public final void d() {
        int a;
        ypa[] ypaVarArr = this.a.n0;
        int i = ypaVarArr[0].F;
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i == 3) {
                    a = am.M(100.0f);
                } else if (i != 4) {
                    a = i != 5 ? am.M(58.0f) : am.M(60.0f);
                }
            }
            a = am.M(56.0f);
        } else {
            a = ira.a(1);
        }
        ypa ypaVar = ypaVarArr[0];
        int i2 = ypaVar.F;
        foa foaVar = ypaVar.x;
        if ((i2 == 0 ? (foaVar.K0() / r6.p1[0]) * a : foaVar.K0() * a) < ypaVarArr[0].h.getMeasuredHeight() * 1.2f) {
            ypaVarArr[0].h.C0(0);
            return;
        }
        n17 n17Var = ypaVarArr[0].E;
        n17Var.b = 1;
        n17Var.c(0, 0, false);
    }
}
