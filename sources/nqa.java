// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class nqa implements y3a {
    public final /* synthetic */ qsa a;

    public nqa(qsa qsaVar) {
        this.a = qsaVar;
    }

    @Override // y3a
    public final void a(float f) {
        qsa qsaVar = this.a;
        t7 t7Var = qsaVar.q0;
        kra[] kraVarArr = qsaVar.n0;
        if (f != 1.0f || kraVarArr[1].getVisibility() == 0) {
            if (qsaVar.k1) {
                kraVarArr[0].setTranslationX((-f) * r4.getMeasuredWidth());
                kraVarArr[1].setTranslationX(kraVarArr[0].getMeasuredWidth() - (kraVarArr[0].getMeasuredWidth() * f));
            } else {
                kraVarArr[0].setTranslationX(r4.getMeasuredWidth() * f);
                kraVarArr[1].setTranslationX((kraVarArr[0].getMeasuredWidth() * f) - kraVarArr[0].getMeasuredWidth());
            }
            qsaVar.X0(qsaVar.getTabProgress());
            float W = qsaVar.W(f);
            qsaVar.s0 = W;
            qsaVar.u0.setVisibility((W == 0.0f || !qsaVar.s() || qsaVar.n0()) ? 4 : 0);
            if (t7Var == null || qsaVar.s()) {
                qsaVar.r0 = qsaVar.X(f);
                qsaVar.Q1();
            } else {
                qsaVar.setSearchItemVisibility(qsaVar.w0() ? 8 : 4);
                qsaVar.r0 = 0.0f;
            }
            qsaVar.L1(false);
            if (f == 1.0f) {
                kra kraVar = kraVarArr[0];
                kraVarArr[0] = kraVarArr[1];
                kraVarArr[1] = kraVar;
                kraVar.setVisibility(8);
                if (t7Var != null && qsaVar.A0 == 2) {
                    qsaVar.setSearchItemVisibility(qsaVar.w0() ? 8 : 4);
                }
                qsaVar.A0 = (byte) 0;
                qsaVar.u1();
            }
        }
    }

    @Override // y3a
    public final void c(int i, boolean z) {
        qsa qsaVar = this.a;
        kra[] kraVarArr = qsaVar.n0;
        if (kraVarArr[0].F == i) {
            return;
        }
        ppa ppaVar = qsaVar.c0;
        if (ppaVar != null && i == 8) {
            ppaVar.b.h(1.0f, 0);
        }
        kra kraVar = kraVarArr[1];
        kraVar.F = i;
        kraVar.setVisibility(0);
        qsaVar.j0();
        qsaVar.E1(true);
        qsaVar.k1 = z;
        qsaVar.W0();
        qsaVar.m(!qsaVar.t0(i));
        qsaVar.L1(true);
    }

    @Override // y3a
    public final void d() {
        int a;
        kra[] kraVarArr = this.a.n0;
        int i = kraVarArr[0].F;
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
            a = usa.a(1);
        }
        kra kraVar = kraVarArr[0];
        int i2 = kraVar.F;
        rpa rpaVar = kraVar.x;
        if ((i2 == 0 ? (rpaVar.K0() / r6.p1[0]) * a : rpaVar.K0() * a) < kraVarArr[0].h.getMeasuredHeight() * 1.2f) {
            kraVarArr[0].h.D0(0);
            return;
        }
        k27 k27Var = kraVarArr[0].E;
        k27Var.b = 1;
        k27Var.d(0, 0, false, false);
    }

    @Override // y3a
    public final boolean o2(int i, View view) {
        TLRPC.UserFull userFull;
        TLRPC.ProfileTab profileTab;
        qsa qsaVar = this.a;
        e eVar = qsaVar.y1;
        if (eVar != null) {
            boolean p0 = qsaVar.p0();
            if (qsa.a0(i, p0) != null) {
                if (p0) {
                    if (bf2.w(5, eVar.getMessagesController().M0(Long.valueOf(qsaVar.g1.id)))) {
                        profileTab = qsaVar.g1.main_tab;
                        if (profileTab != null || (i != qsa.b0(profileTab) && qsaVar.X1 != i)) {
                            s06 K = s06.K(eVar, view);
                            K.Z(cyb.Y(bm.M(24.0f), cyb.r0(qsaVar.I1)));
                            K.b(R.drawable.tabs_reorder, hi6.M0(2131746264, null), new r94(this, p0, i, (byte) 4), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (qsaVar.m1 == eVar.getUserConfig().e() && (userFull = qsaVar.h1) != null) {
                    profileTab = userFull.main_tab;
                    if (profileTab != null) {
                    }
                    s06 K2 = s06.K(eVar, view);
                    K2.Z(cyb.Y(bm.M(24.0f), cyb.r0(qsaVar.I1)));
                    K2.b(R.drawable.tabs_reorder, hi6.M0(2131746264, null), new r94(this, p0, i, (byte) 4), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }
}
