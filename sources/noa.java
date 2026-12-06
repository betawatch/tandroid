// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class noa implements d2a {
    public final /* synthetic */ oqa a;

    public noa(oqa oqaVar) {
        this.a = oqaVar;
    }

    @Override // d2a
    public final boolean U(int i, View view) {
        TLRPC.UserFull userFull;
        TLRPC.ProfileTab profileTab;
        oqa oqaVar = this.a;
        e eVar = oqaVar.y1;
        if (eVar != null) {
            boolean p0 = oqaVar.p0();
            if (oqa.a0(i, p0) != null) {
                if (p0) {
                    if (se2.w(5, eVar.getMessagesController().M0(Long.valueOf(oqaVar.g1.id)))) {
                        profileTab = oqaVar.g1.main_tab;
                        if (profileTab != null || (i != oqa.b0(profileTab) && oqaVar.X1 != i)) {
                            sy5 K = sy5.K(eVar, view);
                            K.Z(svb.b0(ul.M(24.0f), svb.t0(oqaVar.I1)));
                            K.b(R.drawable.tabs_reorder, fg6.M0(2131746297, null), new y84(this, p0, i, (byte) 4), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (oqaVar.m1 == eVar.getUserConfig().e() && (userFull = oqaVar.h1) != null) {
                    profileTab = userFull.main_tab;
                    if (profileTab != null) {
                    }
                    sy5 K2 = sy5.K(eVar, view);
                    K2.Z(svb.b0(ul.M(24.0f), svb.t0(oqaVar.I1)));
                    K2.b(R.drawable.tabs_reorder, fg6.M0(2131746297, null), new y84(this, p0, i, (byte) 4), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // d2a
    public final void a(float f) {
        oqa oqaVar = this.a;
        t7 t7Var = oqaVar.q0;
        jpa[] jpaVarArr = oqaVar.n0;
        if (f != 1.0f || jpaVarArr[1].getVisibility() == 0) {
            if (oqaVar.k1) {
                jpaVarArr[0].setTranslationX((-f) * r4.getMeasuredWidth());
                jpaVarArr[1].setTranslationX(jpaVarArr[0].getMeasuredWidth() - (jpaVarArr[0].getMeasuredWidth() * f));
            } else {
                jpaVarArr[0].setTranslationX(r4.getMeasuredWidth() * f);
                jpaVarArr[1].setTranslationX((jpaVarArr[0].getMeasuredWidth() * f) - jpaVarArr[0].getMeasuredWidth());
            }
            oqaVar.X0(oqaVar.getTabProgress());
            float W = oqaVar.W(f);
            oqaVar.s0 = W;
            oqaVar.u0.setVisibility((W == 0.0f || !oqaVar.r() || oqaVar.n0()) ? 4 : 0);
            if (t7Var == null || oqaVar.r()) {
                oqaVar.r0 = oqaVar.X(f);
                oqaVar.Q1();
            } else {
                oqaVar.setSearchItemVisibility(oqaVar.w0() ? 8 : 4);
                oqaVar.r0 = 0.0f;
            }
            oqaVar.L1(false);
            if (f == 1.0f) {
                jpa jpaVar = jpaVarArr[0];
                jpaVarArr[0] = jpaVarArr[1];
                jpaVarArr[1] = jpaVar;
                jpaVar.setVisibility(8);
                if (t7Var != null && oqaVar.A0 == 2) {
                    oqaVar.setSearchItemVisibility(oqaVar.w0() ? 8 : 4);
                }
                oqaVar.A0 = (byte) 0;
                oqaVar.u1();
            }
        }
    }

    @Override // d2a
    public final void c(int i, boolean z) {
        oqa oqaVar = this.a;
        jpa[] jpaVarArr = oqaVar.n0;
        if (jpaVarArr[0].F == i) {
            return;
        }
        pna pnaVar = oqaVar.c0;
        if (pnaVar != null && i == 8) {
            pnaVar.b.g(1.0f, 0);
        }
        jpa jpaVar = jpaVarArr[1];
        jpaVar.F = i;
        jpaVar.setVisibility(0);
        oqaVar.j0();
        oqaVar.E1(true);
        oqaVar.k1 = z;
        oqaVar.W0();
        oqaVar.m(!oqaVar.t0(i));
        oqaVar.L1(true);
    }

    @Override // d2a
    public final void d() {
        int a;
        jpa[] jpaVarArr = this.a.n0;
        int i = jpaVarArr[0].F;
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i == 3) {
                    a = ul.M(100.0f);
                } else if (i != 4) {
                    a = i != 5 ? ul.M(58.0f) : ul.M(60.0f);
                }
            }
            a = ul.M(56.0f);
        } else {
            a = tqa.a(1);
        }
        jpa jpaVar = jpaVarArr[0];
        int i2 = jpaVar.F;
        rna rnaVar = jpaVar.x;
        if ((i2 == 0 ? (rnaVar.K0() / r6.p1[0]) * a : rnaVar.K0() * a) < jpaVarArr[0].h.getMeasuredHeight() * 1.2f) {
            jpaVarArr[0].h.C0(0);
            return;
        }
        v07 v07Var = jpaVarArr[0].E;
        v07Var.b = 1;
        v07Var.o(0, 0, false, false);
    }
}
