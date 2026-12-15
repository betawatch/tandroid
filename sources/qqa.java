// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qqa implements b4a {
    public final /* synthetic */ tsa a;

    public qqa(tsa tsaVar) {
        this.a = tsaVar;
    }

    @Override // b4a
    public final void a(float f) {
        tsa tsaVar = this.a;
        t7 t7Var = tsaVar.q0;
        nra[] nraVarArr = tsaVar.n0;
        if (f != 1.0f || nraVarArr[1].getVisibility() == 0) {
            if (tsaVar.k1) {
                nraVarArr[0].setTranslationX((-f) * r4.getMeasuredWidth());
                nraVarArr[1].setTranslationX(nraVarArr[0].getMeasuredWidth() - (nraVarArr[0].getMeasuredWidth() * f));
            } else {
                nraVarArr[0].setTranslationX(r4.getMeasuredWidth() * f);
                nraVarArr[1].setTranslationX((nraVarArr[0].getMeasuredWidth() * f) - nraVarArr[0].getMeasuredWidth());
            }
            tsaVar.X0(tsaVar.getTabProgress());
            float W = tsaVar.W(f);
            tsaVar.s0 = W;
            tsaVar.u0.setVisibility((W == 0.0f || !tsaVar.s() || tsaVar.n0()) ? 4 : 0);
            if (t7Var == null || tsaVar.s()) {
                tsaVar.r0 = tsaVar.X(f);
                tsaVar.Q1();
            } else {
                tsaVar.setSearchItemVisibility(tsaVar.w0() ? 8 : 4);
                tsaVar.r0 = 0.0f;
            }
            tsaVar.L1(false);
            if (f == 1.0f) {
                nra nraVar = nraVarArr[0];
                nraVarArr[0] = nraVarArr[1];
                nraVarArr[1] = nraVar;
                nraVar.setVisibility(8);
                if (t7Var != null && tsaVar.A0 == 2) {
                    tsaVar.setSearchItemVisibility(tsaVar.w0() ? 8 : 4);
                }
                tsaVar.A0 = (byte) 0;
                tsaVar.u1();
            }
        }
    }

    @Override // b4a
    public final void c(int i, boolean z) {
        tsa tsaVar = this.a;
        nra[] nraVarArr = tsaVar.n0;
        if (nraVarArr[0].F == i) {
            return;
        }
        spa spaVar = tsaVar.c0;
        if (spaVar != null && i == 8) {
            spaVar.b.h(1.0f, 0);
        }
        nra nraVar = nraVarArr[1];
        nraVar.F = i;
        nraVar.setVisibility(0);
        tsaVar.j0();
        tsaVar.E1(true);
        tsaVar.k1 = z;
        tsaVar.W0();
        tsaVar.m(!tsaVar.t0(i));
        tsaVar.L1(true);
    }

    @Override // b4a
    public final void d() {
        int a;
        nra[] nraVarArr = this.a.n0;
        int i = nraVarArr[0].F;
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
            a = xsa.a(1);
        }
        nra nraVar = nraVarArr[0];
        int i2 = nraVar.F;
        upa upaVar = nraVar.x;
        if ((i2 == 0 ? (upaVar.K0() / r6.p1[0]) * a : upaVar.K0() * a) < nraVarArr[0].h.getMeasuredHeight() * 1.2f) {
            nraVarArr[0].h.D0(0);
            return;
        }
        n27 n27Var = nraVarArr[0].E;
        n27Var.b = 1;
        n27Var.d(0, 0, false, false);
    }

    @Override // b4a
    public final boolean o2(int i, View view) {
        TLRPC.UserFull userFull;
        TLRPC.ProfileTab profileTab;
        tsa tsaVar = this.a;
        e eVar = tsaVar.y1;
        if (eVar != null) {
            boolean p0 = tsaVar.p0();
            if (tsa.a0(i, p0) != null) {
                if (p0) {
                    if (bf2.w(5, eVar.getMessagesController().M0(Long.valueOf(tsaVar.g1.id)))) {
                        profileTab = tsaVar.g1.main_tab;
                        if (profileTab != null || (i != tsa.b0(profileTab) && tsaVar.X1 != i)) {
                            v06 K = v06.K(eVar, view);
                            K.Z(gyb.Y(bm.M(24.0f), gyb.r0(tsaVar.I1)));
                            K.b(R.drawable.tabs_reorder, ki6.M0(2131746264, null), new s94(this, p0, i, (byte) 4), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (tsaVar.m1 == eVar.getUserConfig().e() && (userFull = tsaVar.h1) != null) {
                    profileTab = userFull.main_tab;
                    if (profileTab != null) {
                    }
                    v06 K2 = v06.K(eVar, view);
                    K2.Z(gyb.Y(bm.M(24.0f), gyb.r0(tsaVar.I1)));
                    K2.b(R.drawable.tabs_reorder, ki6.M0(2131746264, null), new s94(this, p0, i, (byte) 4), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }
}
