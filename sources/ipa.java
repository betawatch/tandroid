// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ipa implements y2a {
    public final /* synthetic */ kra a;

    public ipa(kra kraVar) {
        this.a = kraVar;
    }

    @Override // y2a
    public final boolean U(int i, View view) {
        TLRPC.UserFull userFull;
        TLRPC.ProfileTab profileTab;
        kra kraVar = this.a;
        e eVar = kraVar.y1;
        if (eVar != null) {
            boolean p0 = kraVar.p0();
            if (kra.a0(i, p0) != null) {
                if (p0) {
                    if (we2.w(5, eVar.getMessagesController().M0(Long.valueOf(kraVar.g1.id)))) {
                        profileTab = kraVar.g1.main_tab;
                        if (profileTab != null || (i != kra.b0(profileTab) && kraVar.X1 != i)) {
                            wz5 K = wz5.K(eVar, view);
                            K.Z(nwb.b0(bm.M(24.0f), nwb.t0(kraVar.I1)));
                            K.b(R.drawable.tabs_reorder, kh6.M0(2131746288, null), new c94(this, p0, i, (byte) 4), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (kraVar.m1 == eVar.getUserConfig().e() && (userFull = kraVar.h1) != null) {
                    profileTab = userFull.main_tab;
                    if (profileTab != null) {
                    }
                    wz5 K2 = wz5.K(eVar, view);
                    K2.Z(nwb.b0(bm.M(24.0f), nwb.t0(kraVar.I1)));
                    K2.b(R.drawable.tabs_reorder, kh6.M0(2131746288, null), new c94(this, p0, i, (byte) 4), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // y2a
    public final void a(float f) {
        kra kraVar = this.a;
        t7 t7Var = kraVar.q0;
        eqa[] eqaVarArr = kraVar.n0;
        if (f != 1.0f || eqaVarArr[1].getVisibility() == 0) {
            if (kraVar.k1) {
                eqaVarArr[0].setTranslationX((-f) * r4.getMeasuredWidth());
                eqaVarArr[1].setTranslationX(eqaVarArr[0].getMeasuredWidth() - (eqaVarArr[0].getMeasuredWidth() * f));
            } else {
                eqaVarArr[0].setTranslationX(r4.getMeasuredWidth() * f);
                eqaVarArr[1].setTranslationX((eqaVarArr[0].getMeasuredWidth() * f) - eqaVarArr[0].getMeasuredWidth());
            }
            kraVar.X0(kraVar.getTabProgress());
            float W = kraVar.W(f);
            kraVar.s0 = W;
            kraVar.u0.setVisibility((W == 0.0f || !kraVar.s() || kraVar.n0()) ? 4 : 0);
            if (t7Var == null || kraVar.s()) {
                kraVar.r0 = kraVar.X(f);
                kraVar.Q1();
            } else {
                kraVar.setSearchItemVisibility(kraVar.w0() ? 8 : 4);
                kraVar.r0 = 0.0f;
            }
            kraVar.L1(false);
            if (f == 1.0f) {
                eqa eqaVar = eqaVarArr[0];
                eqaVarArr[0] = eqaVarArr[1];
                eqaVarArr[1] = eqaVar;
                eqaVar.setVisibility(8);
                if (t7Var != null && kraVar.A0 == 2) {
                    kraVar.setSearchItemVisibility(kraVar.w0() ? 8 : 4);
                }
                kraVar.A0 = (byte) 0;
                kraVar.u1();
            }
        }
    }

    @Override // y2a
    public final void c(int i, boolean z) {
        kra kraVar = this.a;
        eqa[] eqaVarArr = kraVar.n0;
        if (eqaVarArr[0].F == i) {
            return;
        }
        koa koaVar = kraVar.c0;
        if (koaVar != null && i == 8) {
            koaVar.b.g(1.0f, 0);
        }
        eqa eqaVar = eqaVarArr[1];
        eqaVar.F = i;
        eqaVar.setVisibility(0);
        kraVar.j0();
        kraVar.E1(true);
        kraVar.k1 = z;
        kraVar.W0();
        kraVar.m(!kraVar.t0(i));
        kraVar.L1(true);
    }

    @Override // y2a
    public final void d() {
        int a;
        eqa[] eqaVarArr = this.a.n0;
        int i = eqaVarArr[0].F;
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i == 3) {
                    a = bm.M(100.0f);
                } else if (i != 4) {
                    a = i != 5 ? bm.M(58.0f) : bm.M(60.0f);
                }
            }
            a = bm.M(56.0f);
        } else {
            a = pra.a(1);
        }
        eqa eqaVar = eqaVarArr[0];
        int i2 = eqaVar.F;
        moa moaVar = eqaVar.x;
        if ((i2 == 0 ? (moaVar.K0() / r6.p1[0]) * a : moaVar.K0() * a) < eqaVarArr[0].h.getMeasuredHeight() * 1.2f) {
            eqaVarArr[0].h.C0(0);
            return;
        }
        z17 z17Var = eqaVarArr[0].E;
        z17Var.b = 1;
        z17Var.n(0, 0, false, false);
    }
}
