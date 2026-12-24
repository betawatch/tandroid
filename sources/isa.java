// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class isa implements v5a {
    public final /* synthetic */ kua a;

    public isa(kua kuaVar) {
        this.a = kuaVar;
    }

    @Override // v5a
    public final boolean H0(int i, View view) {
        TLRPC.UserFull userFull;
        TLRPC.ProfileTab profileTab;
        kua kuaVar = this.a;
        e eVar = kuaVar.h1;
        if (eVar != null) {
            boolean p0 = kuaVar.p0();
            if (kua.Z(i, p0) != null) {
                if (p0) {
                    if (bf2.w(5, eVar.getMessagesController().M0(Long.valueOf(kuaVar.T0.id)))) {
                        profileTab = kuaVar.T0.main_tab;
                        if (profileTab != null || (i != kua.a0(profileTab) && kuaVar.F1 != i)) {
                            g16 K = g16.K(eVar, view);
                            K.Z(p0c.Z(bm.M(24.0f), p0c.u0(p0c.X5, kuaVar.r1)));
                            K.b(R.drawable.tabs_reorder, wi6.M0(2131746214, null), new p94(this, p0, i, (byte) 4), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (kuaVar.Z0 == eVar.getUserConfig().e() && (userFull = kuaVar.U0) != null) {
                    profileTab = userFull.main_tab;
                    if (profileTab != null) {
                    }
                    g16 K2 = g16.K(eVar, view);
                    K2.Z(p0c.Z(bm.M(24.0f), p0c.u0(p0c.X5, kuaVar.r1)));
                    K2.b(R.drawable.tabs_reorder, wi6.M0(2131746214, null), new p94(this, p0, i, (byte) 4), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // v5a
    public final void a(float f) {
        kua kuaVar = this.a;
        t7 t7Var = kuaVar.b0;
        gta[] gtaVarArr = kuaVar.V;
        if (f != 1.0f || gtaVarArr[1].getVisibility() == 0) {
            if (kuaVar.X0) {
                gtaVarArr[0].setTranslationX((-f) * r4.getMeasuredWidth());
                gtaVarArr[1].setTranslationX(gtaVarArr[0].getMeasuredWidth() - (gtaVarArr[0].getMeasuredWidth() * f));
            } else {
                gtaVarArr[0].setTranslationX(r4.getMeasuredWidth() * f);
                gtaVarArr[1].setTranslationX((gtaVarArr[0].getMeasuredWidth() * f) - gtaVarArr[0].getMeasuredWidth());
            }
            kuaVar.Z0(kuaVar.getTabProgress());
            float V = kuaVar.V(f);
            kuaVar.d0 = V;
            kuaVar.f0.setVisibility((V == 0.0f || !kuaVar.q() || kuaVar.n0()) ? 4 : 0);
            if (t7Var == null || kuaVar.q()) {
                kuaVar.c0 = kuaVar.W(f);
                kuaVar.Q1();
            } else {
                kuaVar.setSearchItemVisibility(kuaVar.y0() ? 8 : 4);
                kuaVar.c0 = 0.0f;
            }
            kuaVar.L1(false);
            if (f == 1.0f) {
                gta gtaVar = gtaVarArr[0];
                gtaVarArr[0] = gtaVarArr[1];
                gtaVarArr[1] = gtaVar;
                gtaVar.setVisibility(8);
                if (t7Var != null && kuaVar.l0 == 2) {
                    kuaVar.setSearchItemVisibility(kuaVar.y0() ? 8 : 4);
                }
                kuaVar.l0 = (byte) 0;
                kuaVar.v1();
            }
        }
    }

    @Override // v5a
    public final void c(int i, boolean z) {
        kua kuaVar = this.a;
        kuaVar.O0 = true;
        gta[] gtaVarArr = kuaVar.V;
        if (gtaVarArr[0].y == i) {
            return;
        }
        pra praVar = kuaVar.M;
        if (praVar != null && i == 8) {
            praVar.b.h(1.0f, 0);
        }
        gta gtaVar = gtaVarArr[1];
        gtaVar.y = i;
        gtaVar.setVisibility(0);
        kuaVar.j0();
        kuaVar.D1(true);
        kuaVar.X0 = z;
        kuaVar.Y0();
        kuaVar.m(!kuaVar.v0(i));
        kuaVar.L1(true);
    }

    @Override // v5a
    public final void e() {
        int a;
        kua kuaVar = this.a;
        kuaVar.O0 = true;
        kuaVar.w();
        gta[] gtaVarArr = kuaVar.V;
        int i = gtaVarArr[0].y;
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
            a = oua.a(1);
        }
        gta gtaVar = gtaVarArr[0];
        int i2 = gtaVar.y;
        rra rraVar = gtaVar.s;
        if ((i2 == 0 ? (rraVar.K0() / kuaVar.c1[0]) * a : rraVar.K0() * a) < gtaVarArr[0].h.getMeasuredHeight() * 1.2f) {
            gtaVarArr[0].h.E0(0);
            return;
        }
        q37 q37Var = gtaVarArr[0].x;
        q37Var.b = 1;
        q37Var.d(0, 0, false, false);
    }
}
