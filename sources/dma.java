// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class dma implements uz9 {
    public final /* synthetic */ eoa a;

    public dma(eoa eoaVar) {
        this.a = eoaVar;
    }

    @Override // uz9
    public final void a(float f) {
        eoa eoaVar = this.a;
        r7 r7Var = eoaVar.q0;
        zma[] zmaVarArr = eoaVar.n0;
        if (f != 1.0f || zmaVarArr[1].getVisibility() == 0) {
            if (eoaVar.k1) {
                zmaVarArr[0].setTranslationX((-f) * r4.getMeasuredWidth());
                zmaVarArr[1].setTranslationX(zmaVarArr[0].getMeasuredWidth() - (zmaVarArr[0].getMeasuredWidth() * f));
            } else {
                zmaVarArr[0].setTranslationX(r4.getMeasuredWidth() * f);
                zmaVarArr[1].setTranslationX((zmaVarArr[0].getMeasuredWidth() * f) - zmaVarArr[0].getMeasuredWidth());
            }
            eoaVar.T0(eoaVar.getTabProgress());
            float U = eoaVar.U(f);
            eoaVar.s0 = U;
            eoaVar.u0.setVisibility((U == 0.0f || !eoaVar.q() || eoaVar.k0()) ? 4 : 0);
            if (r7Var == null || eoaVar.q()) {
                eoaVar.r0 = eoaVar.V(f);
                eoaVar.L1();
            } else {
                eoaVar.setSearchItemVisibility(eoaVar.s0() ? 8 : 4);
                eoaVar.r0 = 0.0f;
            }
            eoaVar.G1(false);
            if (f == 1.0f) {
                zma zmaVar = zmaVarArr[0];
                zmaVarArr[0] = zmaVarArr[1];
                zmaVarArr[1] = zmaVar;
                zmaVar.setVisibility(8);
                if (r7Var != null && eoaVar.A0 == 2) {
                    eoaVar.setSearchItemVisibility(eoaVar.s0() ? 8 : 4);
                }
                eoaVar.A0 = (byte) 0;
                eoaVar.q1();
            }
        }
    }

    @Override // uz9
    public final void c(int i, boolean z) {
        eoa eoaVar = this.a;
        zma[] zmaVarArr = eoaVar.n0;
        if (zmaVarArr[0].F == i) {
            return;
        }
        fla flaVar = eoaVar.c0;
        if (flaVar != null && i == 8) {
            flaVar.b.g(1.0f, 0);
        }
        zma zmaVar = zmaVarArr[1];
        zmaVar.F = i;
        zmaVar.setVisibility(0);
        eoaVar.g0();
        eoaVar.z1(true);
        eoaVar.k1 = z;
        eoaVar.S0();
        eoaVar.j(!eoaVar.p0(i));
        eoaVar.G1(true);
    }

    @Override // uz9
    public final void e() {
        int a;
        zma[] zmaVarArr = this.a.n0;
        int i = zmaVarArr[0].F;
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i == 3) {
                    a = gl.M(100.0f);
                } else if (i != 4) {
                    a = i != 5 ? gl.M(58.0f) : gl.M(60.0f);
                }
            }
            a = gl.M(56.0f);
        } else {
            a = joa.a(1);
        }
        zma zmaVar = zmaVarArr[0];
        int i2 = zmaVar.F;
        hla hlaVar = zmaVar.x;
        if ((i2 == 0 ? (hlaVar.K0() / r6.p1[0]) * a : hlaVar.K0() * a) < zmaVarArr[0].h.getMeasuredHeight() * 1.2f) {
            zmaVarArr[0].h.C0(0);
            return;
        }
        lz6 lz6Var = zmaVarArr[0].E;
        lz6Var.b = 1;
        lz6Var.n(0, 0, false, false);
    }

    @Override // uz9
    public final boolean w0(int i, View view) {
        TLRPC.UserFull userFull;
        TLRPC.ProfileTab profileTab;
        eoa eoaVar = this.a;
        e eVar = eoaVar.y1;
        if (eVar != null) {
            boolean m0 = eoaVar.m0();
            if (eoa.Y(i, m0) != null) {
                if (m0) {
                    if (ae2.w(5, eVar.getMessagesController().M0(Long.valueOf(eoaVar.g1.id)))) {
                        profileTab = eoaVar.g1.main_tab;
                        if (profileTab != null || (i != eoa.Z(profileTab) && eoaVar.V1 != i)) {
                            ix5 K = ix5.K(eVar, view);
                            K.Z(ctb.b0(gl.M(24.0f), ctb.w0(null, ctb.d6, false)));
                            K.b(R.drawable.tabs_reorder, ve6.M0(2131746341, null), new a84(this, m0, i, (byte) 4), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (eoaVar.m1 == eVar.getUserConfig().e() && (userFull = eoaVar.h1) != null) {
                    profileTab = userFull.main_tab;
                    if (profileTab != null) {
                    }
                    ix5 K2 = ix5.K(eVar, view);
                    K2.Z(ctb.b0(gl.M(24.0f), ctb.w0(null, ctb.d6, false)));
                    K2.b(R.drawable.tabs_reorder, ve6.M0(2131746341, null), new a84(this, m0, i, (byte) 4), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }
}
