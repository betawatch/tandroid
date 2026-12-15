// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class kqa implements v3a {
    public final /* synthetic */ nsa a;

    public kqa(nsa nsaVar) {
        this.a = nsaVar;
    }

    @Override // v3a
    public final void a(float f) {
        nsa nsaVar = this.a;
        t7 t7Var = nsaVar.q0;
        gra[] graVarArr = nsaVar.n0;
        if (f != 1.0f || graVarArr[1].getVisibility() == 0) {
            if (nsaVar.k1) {
                graVarArr[0].setTranslationX((-f) * r4.getMeasuredWidth());
                graVarArr[1].setTranslationX(graVarArr[0].getMeasuredWidth() - (graVarArr[0].getMeasuredWidth() * f));
            } else {
                graVarArr[0].setTranslationX(r4.getMeasuredWidth() * f);
                graVarArr[1].setTranslationX((graVarArr[0].getMeasuredWidth() * f) - graVarArr[0].getMeasuredWidth());
            }
            nsaVar.X0(nsaVar.getTabProgress());
            float W = nsaVar.W(f);
            nsaVar.s0 = W;
            nsaVar.u0.setVisibility((W == 0.0f || !nsaVar.s() || nsaVar.n0()) ? 4 : 0);
            if (t7Var == null || nsaVar.s()) {
                nsaVar.r0 = nsaVar.X(f);
                nsaVar.Q1();
            } else {
                nsaVar.setSearchItemVisibility(nsaVar.w0() ? 8 : 4);
                nsaVar.r0 = 0.0f;
            }
            nsaVar.L1(false);
            if (f == 1.0f) {
                gra graVar = graVarArr[0];
                graVarArr[0] = graVarArr[1];
                graVarArr[1] = graVar;
                graVar.setVisibility(8);
                if (t7Var != null && nsaVar.A0 == 2) {
                    nsaVar.setSearchItemVisibility(nsaVar.w0() ? 8 : 4);
                }
                nsaVar.A0 = (byte) 0;
                nsaVar.u1();
            }
        }
    }

    @Override // v3a
    public final void c(int i, boolean z) {
        nsa nsaVar = this.a;
        gra[] graVarArr = nsaVar.n0;
        if (graVarArr[0].F == i) {
            return;
        }
        mpa mpaVar = nsaVar.c0;
        if (mpaVar != null && i == 8) {
            mpaVar.b.h(1.0f, 0);
        }
        gra graVar = graVarArr[1];
        graVar.F = i;
        graVar.setVisibility(0);
        nsaVar.j0();
        nsaVar.E1(true);
        nsaVar.k1 = z;
        nsaVar.W0();
        nsaVar.m(!nsaVar.t0(i));
        nsaVar.L1(true);
    }

    @Override // v3a
    public final void d() {
        int a;
        gra[] graVarArr = this.a.n0;
        int i = graVarArr[0].F;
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
            a = rsa.a(1);
        }
        gra graVar = graVarArr[0];
        int i2 = graVar.F;
        opa opaVar = graVar.x;
        if ((i2 == 0 ? (opaVar.K0() / r6.p1[0]) * a : opaVar.K0() * a) < graVarArr[0].h.getMeasuredHeight() * 1.2f) {
            graVarArr[0].h.D0(0);
            return;
        }
        h27 h27Var = graVarArr[0].E;
        h27Var.b = 1;
        h27Var.d(0, 0, false, false);
    }

    @Override // v3a
    public final boolean o2(int i, View view) {
        TLRPC.UserFull userFull;
        TLRPC.ProfileTab profileTab;
        nsa nsaVar = this.a;
        e eVar = nsaVar.y1;
        if (eVar != null) {
            boolean p0 = nsaVar.p0();
            if (nsa.a0(i, p0) != null) {
                if (p0) {
                    if (bf2.w(5, eVar.getMessagesController().M0(Long.valueOf(nsaVar.g1.id)))) {
                        profileTab = nsaVar.g1.main_tab;
                        if (profileTab != null || (i != nsa.b0(profileTab) && nsaVar.X1 != i)) {
                            q06 K = q06.K(eVar, view);
                            K.Z(vxb.Y(bm.M(24.0f), vxb.r0(nsaVar.I1)));
                            K.b(R.drawable.tabs_reorder, fi6.M0(2131746264, null), new p94(this, p0, i, (byte) 4), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (nsaVar.m1 == eVar.getUserConfig().e() && (userFull = nsaVar.h1) != null) {
                    profileTab = userFull.main_tab;
                    if (profileTab != null) {
                    }
                    q06 K2 = q06.K(eVar, view);
                    K2.Z(vxb.Y(bm.M(24.0f), vxb.r0(nsaVar.I1)));
                    K2.b(R.drawable.tabs_reorder, fi6.M0(2131746264, null), new p94(this, p0, i, (byte) 4), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }
}
