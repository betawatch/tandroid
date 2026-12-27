// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rya implements yba {
    public final /* synthetic */ t0b a;

    public rya(t0b t0bVar) {
        this.a = t0bVar;
    }

    @Override // yba, one
    public final void a(float f) {
        t0b t0bVar = this.a;
        t7 t7Var = t0bVar.e0;
        pza[] pzaVarArr = t0bVar.b0;
        if (f != 1.0f || pzaVarArr[1].getVisibility() == 0) {
            if (t0bVar.a1) {
                pzaVarArr[0].setTranslationX((-f) * r4.getMeasuredWidth());
                pzaVarArr[1].setTranslationX(pzaVarArr[0].getMeasuredWidth() - (pzaVarArr[0].getMeasuredWidth() * f));
            } else {
                pzaVarArr[0].setTranslationX(r4.getMeasuredWidth() * f);
                pzaVarArr[1].setTranslationX((pzaVarArr[0].getMeasuredWidth() * f) - pzaVarArr[0].getMeasuredWidth());
            }
            t0bVar.Z0(t0bVar.getTabProgress());
            float V = t0bVar.V(f);
            t0bVar.g0 = V;
            t0bVar.i0.setVisibility((V == 0.0f || !t0bVar.q() || t0bVar.n0()) ? 4 : 0);
            if (t7Var == null || t0bVar.q()) {
                t0bVar.f0 = t0bVar.W(f);
                t0bVar.Q1();
            } else {
                t0bVar.setSearchItemVisibility(t0bVar.y0() ? 8 : 4);
                t0bVar.f0 = 0.0f;
            }
            t0bVar.L1(false);
            if (f == 1.0f) {
                pza pzaVar = pzaVarArr[0];
                pzaVarArr[0] = pzaVarArr[1];
                pzaVarArr[1] = pzaVar;
                pzaVar.setVisibility(8);
                if (t7Var != null && t0bVar.o0 == 2) {
                    t0bVar.setSearchItemVisibility(t0bVar.y0() ? 8 : 4);
                }
                t0bVar.o0 = (byte) 0;
                t0bVar.v1();
            }
        }
    }

    @Override // yba, one
    public final void d(int i, boolean z) {
        t0b t0bVar = this.a;
        t0bVar.R0 = true;
        pza[] pzaVarArr = t0bVar.b0;
        if (pzaVarArr[0].y == i) {
            return;
        }
        yxa yxaVar = t0bVar.P;
        if (yxaVar != null && i == 8) {
            yxaVar.b.h(1.0f, 0);
        }
        pza pzaVar = pzaVarArr[1];
        pzaVar.y = i;
        pzaVar.setVisibility(0);
        t0bVar.j0();
        t0bVar.D1(true);
        t0bVar.a1 = z;
        t0bVar.Y0();
        t0bVar.m(!t0bVar.v0(i));
        t0bVar.L1(true);
    }

    @Override // yba
    public final void f() {
        int a;
        t0b t0bVar = this.a;
        t0bVar.R0 = true;
        t0bVar.w();
        pza[] pzaVarArr = t0bVar.b0;
        int i = pzaVarArr[0].y;
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i == 3) {
                    a = an.M(100.0f);
                } else if (i != 4) {
                    a = i != 5 ? an.M(58.0f) : an.M(60.0f);
                }
            }
            a = an.M(56.0f);
        } else {
            a = x0b.a(1);
        }
        pza pzaVar = pzaVarArr[0];
        int i2 = pzaVar.y;
        aya ayaVar = pzaVar.s;
        if ((i2 == 0 ? (ayaVar.K0() / t0bVar.f1[0]) * a : ayaVar.K0() * a) < pzaVarArr[0].h.getMeasuredHeight() * 1.2f) {
            pzaVarArr[0].h.E0(0);
            return;
        }
        v87 v87Var = pzaVarArr[0].x;
        v87Var.b = 1;
        v87Var.d(0, 0, false, false);
    }

    @Override // yba
    public final boolean o1(int i, View view) {
        TLRPC.UserFull userFull;
        w5c w5cVar;
        t0b t0bVar = this.a;
        e eVar = t0bVar.k1;
        if (eVar != null) {
            boolean p0 = t0bVar.p0();
            if (t0b.Z(i, p0) != null) {
                if (p0) {
                    if (xg2.w(5, eVar.getMessagesController().O0(Long.valueOf(t0bVar.W0.id)))) {
                        w5cVar = t0bVar.W0.main_tab;
                        if (w5cVar != null || (i != t0b.a0(w5cVar) && t0bVar.I1 != i)) {
                            w66 K = w66.K(eVar, view);
                            K.Z(fqd.Z(an.M(24.0f), fqd.u0(fqd.X5, t0bVar.u1)));
                            K.b(R.drawable.tabs_reorder, oo6.M0(2131746186, null), new td4(this, p0, i, (byte) 5), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (t0bVar.c1 == eVar.getUserConfig().e() && (userFull = t0bVar.X0) != null) {
                    w5cVar = userFull.main_tab;
                    if (w5cVar != null) {
                    }
                    w66 K2 = w66.K(eVar, view);
                    K2.Z(fqd.Z(an.M(24.0f), fqd.u0(fqd.X5, t0bVar.u1)));
                    K2.b(R.drawable.tabs_reorder, oo6.M0(2131746186, null), new td4(this, p0, i, (byte) 5), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }
}
