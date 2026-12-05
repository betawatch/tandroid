// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class boa implements s1a {
    public final /* synthetic */ bqa a;

    public boa(bqa bqaVar) {
        this.a = bqaVar;
    }

    @Override // s1a
    public final void a(float f) {
        bqa bqaVar = this.a;
        s7 s7Var = bqaVar.q0;
        xoa[] xoaVarArr = bqaVar.n0;
        if (f != 1.0f || xoaVarArr[1].getVisibility() == 0) {
            if (bqaVar.k1) {
                xoaVarArr[0].setTranslationX((-f) * r4.getMeasuredWidth());
                xoaVarArr[1].setTranslationX(xoaVarArr[0].getMeasuredWidth() - (xoaVarArr[0].getMeasuredWidth() * f));
            } else {
                xoaVarArr[0].setTranslationX(r4.getMeasuredWidth() * f);
                xoaVarArr[1].setTranslationX((xoaVarArr[0].getMeasuredWidth() * f) - xoaVarArr[0].getMeasuredWidth());
            }
            bqaVar.X0(bqaVar.getTabProgress());
            float W = bqaVar.W(f);
            bqaVar.s0 = W;
            bqaVar.u0.setVisibility((W == 0.0f || !bqaVar.s() || bqaVar.n0()) ? 4 : 0);
            if (s7Var == null || bqaVar.s()) {
                bqaVar.r0 = bqaVar.X(f);
                bqaVar.Q1();
            } else {
                bqaVar.setSearchItemVisibility(bqaVar.w0() ? 8 : 4);
                bqaVar.r0 = 0.0f;
            }
            bqaVar.L1(false);
            if (f == 1.0f) {
                xoa xoaVar = xoaVarArr[0];
                xoaVarArr[0] = xoaVarArr[1];
                xoaVarArr[1] = xoaVar;
                xoaVar.setVisibility(8);
                if (s7Var != null && bqaVar.A0 == 2) {
                    bqaVar.setSearchItemVisibility(bqaVar.w0() ? 8 : 4);
                }
                bqaVar.A0 = (byte) 0;
                bqaVar.u1();
            }
        }
    }

    @Override // s1a
    public final void c(int i, boolean z) {
        bqa bqaVar = this.a;
        xoa[] xoaVarArr = bqaVar.n0;
        if (xoaVarArr[0].F == i) {
            return;
        }
        dna dnaVar = bqaVar.c0;
        if (dnaVar != null && i == 8) {
            dnaVar.b.g(1.0f, 0);
        }
        xoa xoaVar = xoaVarArr[1];
        xoaVar.F = i;
        xoaVar.setVisibility(0);
        bqaVar.j0();
        bqaVar.E1(true);
        bqaVar.k1 = z;
        bqaVar.W0();
        bqaVar.m(!bqaVar.t0(i));
        bqaVar.L1(true);
    }

    @Override // s1a
    public final void e() {
        int a;
        xoa[] xoaVarArr = this.a.n0;
        int i = xoaVarArr[0].F;
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i == 3) {
                    a = pl.M(100.0f);
                } else if (i != 4) {
                    a = i != 5 ? pl.M(58.0f) : pl.M(60.0f);
                }
            }
            a = pl.M(56.0f);
        } else {
            a = gqa.a(1);
        }
        xoa xoaVar = xoaVarArr[0];
        int i2 = xoaVar.F;
        fna fnaVar = xoaVar.x;
        if ((i2 == 0 ? (fnaVar.K0() / r6.p1[0]) * a : fnaVar.K0() * a) < xoaVarArr[0].h.getMeasuredHeight() * 1.2f) {
            xoaVarArr[0].h.C0(0);
            return;
        }
        p07 p07Var = xoaVarArr[0].E;
        p07Var.b = 1;
        p07Var.n(0, 0, false, false);
    }

    @Override // s1a
    public final boolean x0(int i, View view) {
        TLRPC.UserFull userFull;
        TLRPC.ProfileTab profileTab;
        bqa bqaVar = this.a;
        e eVar = bqaVar.y1;
        if (eVar != null) {
            boolean p0 = bqaVar.p0();
            if (bqa.a0(i, p0) != null) {
                if (p0) {
                    if (ne2.w(5, eVar.getMessagesController().M0(Long.valueOf(bqaVar.g1.id)))) {
                        profileTab = bqaVar.g1.main_tab;
                        if (profileTab != null || (i != bqa.b0(profileTab) && bqaVar.X1 != i)) {
                            ny5 K = ny5.K(eVar, view);
                            K.Z(lvb.b0(pl.M(24.0f), lvb.w0(null, lvb.d6, false)));
                            K.b(R.drawable.tabs_reorder, ag6.M0(2131746296, null), new u84(this, p0, i, (byte) 4), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (bqaVar.m1 == eVar.getUserConfig().e() && (userFull = bqaVar.h1) != null) {
                    profileTab = userFull.main_tab;
                    if (profileTab != null) {
                    }
                    ny5 K2 = ny5.K(eVar, view);
                    K2.Z(lvb.b0(pl.M(24.0f), lvb.w0(null, lvb.d6, false)));
                    K2.b(R.drawable.tabs_reorder, ag6.M0(2131746296, null), new u84(this, p0, i, (byte) 4), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }
}
