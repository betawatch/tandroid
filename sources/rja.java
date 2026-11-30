// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class rja implements lx9 {
    public final /* synthetic */ sla a;

    public rja(sla slaVar) {
        this.a = slaVar;
    }

    @Override // lx9
    public final boolean B0(int i, View view) {
        TLRPC.UserFull userFull;
        TLRPC.ProfileTab profileTab;
        sla slaVar = this.a;
        e eVar = slaVar.y1;
        if (eVar != null) {
            boolean m0 = slaVar.m0();
            if (sla.Y(i, m0) != null) {
                if (m0) {
                    if (fd2.w(5, eVar.getMessagesController().M0(Long.valueOf(slaVar.g1.id)))) {
                        profileTab = slaVar.g1.main_tab;
                        if (profileTab != null || (i != sla.Z(profileTab) && slaVar.V1 != i)) {
                            gv5 K = gv5.K(eVar, view);
                            K.Z(pqb.b0(gl.M(24.0f), pqb.w0(null, pqb.d6, false)));
                            K.b(R.drawable.tabs_reorder, sc6.M0(2131746341, null), new c74(this, m0, i, (byte) 4), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (slaVar.m1 == eVar.getUserConfig().e() && (userFull = slaVar.h1) != null) {
                    profileTab = userFull.main_tab;
                    if (profileTab != null) {
                    }
                    gv5 K2 = gv5.K(eVar, view);
                    K2.Z(pqb.b0(gl.M(24.0f), pqb.w0(null, pqb.d6, false)));
                    K2.b(R.drawable.tabs_reorder, sc6.M0(2131746341, null), new c74(this, m0, i, (byte) 4), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // lx9
    public final void a(float f) {
        sla slaVar = this.a;
        r7 r7Var = slaVar.q0;
        nka[] nkaVarArr = slaVar.n0;
        if (f != 1.0f || nkaVarArr[1].getVisibility() == 0) {
            if (slaVar.k1) {
                nkaVarArr[0].setTranslationX((-f) * r4.getMeasuredWidth());
                nkaVarArr[1].setTranslationX(nkaVarArr[0].getMeasuredWidth() - (nkaVarArr[0].getMeasuredWidth() * f));
            } else {
                nkaVarArr[0].setTranslationX(r4.getMeasuredWidth() * f);
                nkaVarArr[1].setTranslationX((nkaVarArr[0].getMeasuredWidth() * f) - nkaVarArr[0].getMeasuredWidth());
            }
            slaVar.T0(slaVar.getTabProgress());
            float U = slaVar.U(f);
            slaVar.s0 = U;
            slaVar.u0.setVisibility((U == 0.0f || !slaVar.q() || slaVar.k0()) ? 4 : 0);
            if (r7Var == null || slaVar.q()) {
                slaVar.r0 = slaVar.V(f);
                slaVar.L1();
            } else {
                slaVar.setSearchItemVisibility(slaVar.s0() ? 8 : 4);
                slaVar.r0 = 0.0f;
            }
            slaVar.G1(false);
            if (f == 1.0f) {
                nka nkaVar = nkaVarArr[0];
                nkaVarArr[0] = nkaVarArr[1];
                nkaVarArr[1] = nkaVar;
                nkaVar.setVisibility(8);
                if (r7Var != null && slaVar.A0 == 2) {
                    slaVar.setSearchItemVisibility(slaVar.s0() ? 8 : 4);
                }
                slaVar.A0 = (byte) 0;
                slaVar.q1();
            }
        }
    }

    @Override // lx9
    public final void c(int i, boolean z) {
        sla slaVar = this.a;
        nka[] nkaVarArr = slaVar.n0;
        if (nkaVarArr[0].F == i) {
            return;
        }
        tia tiaVar = slaVar.c0;
        if (tiaVar != null && i == 8) {
            tiaVar.b.g(1.0f, 0);
        }
        nka nkaVar = nkaVarArr[1];
        nkaVar.F = i;
        nkaVar.setVisibility(0);
        slaVar.g0();
        slaVar.z1(true);
        slaVar.k1 = z;
        slaVar.S0();
        slaVar.j(!slaVar.p0(i));
        slaVar.G1(true);
    }

    @Override // lx9
    public final void e() {
        int a;
        nka[] nkaVarArr = this.a.n0;
        int i = nkaVarArr[0].F;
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
            a = wla.a(1);
        }
        nka nkaVar = nkaVarArr[0];
        int i2 = nkaVar.F;
        via viaVar = nkaVar.x;
        if ((i2 == 0 ? (viaVar.K0() / r6.p1[0]) * a : viaVar.K0() * a) < nkaVarArr[0].h.getMeasuredHeight() * 1.2f) {
            nkaVarArr[0].h.B0(0);
            return;
        }
        lx6 lx6Var = nkaVarArr[0].E;
        lx6Var.b = 1;
        lx6Var.k(0, 0, false, false);
    }
}
