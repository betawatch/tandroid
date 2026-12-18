// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class iya implements rba {
    public final /* synthetic */ m0b a;

    public iya(m0b m0bVar) {
        this.a = m0bVar;
    }

    @Override // rba
    public final boolean V0(int i, View view) {
        TLRPC.UserFull userFull;
        TLRPC.ProfileTab profileTab;
        m0b m0bVar = this.a;
        e eVar = m0bVar.i1;
        if (eVar != null) {
            boolean o0 = m0bVar.o0();
            if (m0b.Y(i, o0) != null) {
                if (o0) {
                    if (dg2.w(5, eVar.getMessagesController().M0(Long.valueOf(m0bVar.U0.id)))) {
                        profileTab = m0bVar.U0.main_tab;
                        if (profileTab != null || (i != m0b.Z(profileTab) && m0bVar.G1 != i)) {
                            y56 K = y56.K(eVar, view);
                            K.Z(j6c.Y(cm.M(24.0f), j6c.r0(m0bVar.s1)));
                            K.b(R.drawable.tabs_reorder, on6.M0(2131746228, null), new wc4(this, o0, i, (byte) 4), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (m0bVar.a1 == eVar.getUserConfig().e() && (userFull = m0bVar.V0) != null) {
                    profileTab = userFull.main_tab;
                    if (profileTab != null) {
                    }
                    y56 K2 = y56.K(eVar, view);
                    K2.Z(j6c.Y(cm.M(24.0f), j6c.r0(m0bVar.s1)));
                    K2.b(R.drawable.tabs_reorder, on6.M0(2131746228, null), new wc4(this, o0, i, (byte) 4), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // rba
    public final void a(float f) {
        m0b m0bVar = this.a;
        t7 t7Var = m0bVar.e0;
        hza[] hzaVarArr = m0bVar.b0;
        if (f != 1.0f || hzaVarArr[1].getVisibility() == 0) {
            if (m0bVar.Y0) {
                hzaVarArr[0].setTranslationX((-f) * r4.getMeasuredWidth());
                hzaVarArr[1].setTranslationX(hzaVarArr[0].getMeasuredWidth() - (hzaVarArr[0].getMeasuredWidth() * f));
            } else {
                hzaVarArr[0].setTranslationX(r4.getMeasuredWidth() * f);
                hzaVarArr[1].setTranslationX((hzaVarArr[0].getMeasuredWidth() * f) - hzaVarArr[0].getMeasuredWidth());
            }
            m0bVar.Y0(m0bVar.getTabProgress());
            float U = m0bVar.U(f);
            m0bVar.g0 = U;
            m0bVar.i0.setVisibility((U == 0.0f || !m0bVar.q() || m0bVar.m0()) ? 4 : 0);
            if (t7Var == null || m0bVar.q()) {
                m0bVar.f0 = m0bVar.V(f);
                m0bVar.P1();
            } else {
                m0bVar.setSearchItemVisibility(m0bVar.x0() ? 8 : 4);
                m0bVar.f0 = 0.0f;
            }
            m0bVar.K1(false);
            if (f == 1.0f) {
                hza hzaVar = hzaVarArr[0];
                hzaVarArr[0] = hzaVarArr[1];
                hzaVarArr[1] = hzaVar;
                hzaVar.setVisibility(8);
                if (t7Var != null && m0bVar.o0 == 2) {
                    m0bVar.setSearchItemVisibility(m0bVar.x0() ? 8 : 4);
                }
                m0bVar.o0 = (byte) 0;
                m0bVar.u1();
            }
        }
    }

    @Override // rba
    public final void d(int i, boolean z) {
        m0b m0bVar = this.a;
        hza[] hzaVarArr = m0bVar.b0;
        if (hzaVarArr[0].y == i) {
            return;
        }
        pxa pxaVar = m0bVar.P;
        if (pxaVar != null && i == 8) {
            pxaVar.b.h(1.0f, 0);
        }
        hza hzaVar = hzaVarArr[1];
        hzaVar.y = i;
        hzaVar.setVisibility(0);
        m0bVar.i0();
        m0bVar.C1(true);
        m0bVar.Y0 = z;
        m0bVar.X0();
        m0bVar.m(!m0bVar.u0(i));
        m0bVar.K1(true);
    }

    @Override // rba
    public final void e() {
        int a;
        m0b m0bVar = this.a;
        m0bVar.w();
        hza[] hzaVarArr = m0bVar.b0;
        int i = hzaVarArr[0].y;
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i == 3) {
                    a = cm.M(100.0f);
                } else if (i != 4) {
                    a = i != 5 ? cm.M(58.0f) : cm.M(60.0f);
                }
            }
            a = cm.M(56.0f);
        } else {
            a = q0b.a(1);
        }
        hza hzaVar = hzaVarArr[0];
        int i2 = hzaVar.y;
        rxa rxaVar = hzaVar.s;
        if ((i2 == 0 ? (rxaVar.K0() / m0bVar.d1[0]) * a : rxaVar.K0() * a) < hzaVarArr[0].h.getMeasuredHeight() * 1.2f) {
            hzaVarArr[0].h.E0(0);
            return;
        }
        f87 f87Var = hzaVarArr[0].x;
        f87Var.b = 1;
        f87Var.d(0, 0, false, false);
    }
}
