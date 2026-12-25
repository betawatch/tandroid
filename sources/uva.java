// default package

import android.graphics.Typeface;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class uva extends kb {
    public final /* synthetic */ vva x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uva(vva vvaVar, vva vvaVar2) {
        super(vvaVar2);
        this.x = vvaVar;
    }

    @Override // kb
    public final boolean b() {
        jwa jwaVar = this.x.k0;
        if (jwaVar.L || !jwaVar.S1) {
            return false;
        }
        return !jwaVar.m1.o();
    }

    @Override // kb
    public final void e(float f, float f2, boolean z) {
        vva vvaVar = this.x;
        jwa jwaVar = vvaVar.k0;
        int i = jwa.S2;
        for (int i2 = 0; i2 < jwaVar.b.getChildCount(); i2++) {
            View childAt = jwaVar.b.getChildAt(i2);
            if (childAt != jwaVar.p1 && childAt != jwaVar.u1 && childAt != jwaVar.M1[1] && childAt != jwaVar.w1 && childAt != jwaVar.l1 && childAt != jwaVar.W1 && childAt != jwaVar.o1) {
                childAt.setTranslationY(f);
            }
        }
        kva kvaVar = jwaVar.z1;
        jwaVar.n2 = f;
        int i3 = vvaVar.f0;
        if (i3 != -1) {
            if (!z) {
                f2 = 1.0f - f2;
            }
            float f3 = 1.0f - f2;
            jwaVar.j2 = (int) ((vvaVar.g0 * f2) + (i3 * f3));
            float f4 = ((i3 - r5) * f3) + f;
            kvaVar.setTranslationY(f4);
            if (z) {
                jwaVar.A1.setTranslationY(f4);
            } else {
                jwaVar.A1.setTranslationY(f4 + jwaVar.z1.getPaddingTop());
            }
        } else {
            int i4 = vvaVar.h0;
            if (i4 != -1) {
                float f5 = 1.0f - f2;
                jwaVar.j2 = (int) ((vvaVar.i0 * f2) + (i4 * f5));
                if (!z) {
                    f5 = f2;
                }
                if (z) {
                    kvaVar.setTranslationY(f - ((i4 - r5) * f2));
                } else {
                    kvaVar.setTranslationY(((r5 - i4) * f5) + f);
                }
            }
        }
        jwaVar.z1.setTopGlowOffset((int) (jwaVar.j2 + jwaVar.n2));
        jwaVar.k1.setTranslationY(jwaVar.j2 + jwaVar.n2);
        jwaVar.K1.setTranslationY(jwaVar.j2 + jwaVar.n2);
        jwaVar.l1.invalidate();
        jwaVar.G0 = jwaVar.n2;
        jwaVar.c.invalidate();
        jwaVar.P0();
        vvaVar.invalidate();
    }

    @Override // kb
    public final void f() {
        jwa jwaVar = this.x.k0;
        ova ovaVar = jwaVar.m1;
        if (ovaVar == null || !ovaVar.o()) {
            Typeface typeface = cn.a;
        }
        jwaVar.l2 = false;
        int i = jwaVar.j2;
        jwaVar.k2 = i;
        jwaVar.z1.setTopGlowOffset(i);
        jwaVar.k1.setTranslationY(jwaVar.j2);
        jwaVar.K1.setTranslationY(jwaVar.j2);
        jwaVar.z1.setTranslationY(0.0f);
        jwaVar.A1.setTranslationY(0.0f);
        jwaVar.P0();
    }

    @Override // kb
    public final void g(boolean z) {
        vva vvaVar = this.x;
        jwa jwaVar = vvaVar.k0;
        int i = jwaVar.k2;
        int i2 = jwaVar.j2;
        if (i != i2) {
            vvaVar.f0 = i;
            vvaVar.g0 = i2;
            jwaVar.l2 = true;
            jwaVar.j2 = i;
            i2 = i;
        } else {
            vvaVar.f0 = -1;
            i = -1;
        }
        int i3 = vvaVar.d0;
        int i4 = vvaVar.e0;
        if (i3 != i4) {
            vvaVar.h0 = 0;
            vvaVar.i0 = 0;
            jwaVar.l2 = true;
            int i5 = i3 - i4;
            if (z) {
                vvaVar.i0 = i5;
            } else {
                vvaVar.i0 = 0 - i5;
                i = vvaVar.g0;
            }
            jwaVar.j2 = i;
            i2 = i;
        } else {
            vvaVar.h0 = -1;
        }
        jwaVar.z1.setTopGlowOffset((int) (jwaVar.n2 + i2));
        jwaVar.k1.setTranslationY(jwaVar.n2 + jwaVar.j2);
        jwaVar.K1.setTranslationY(jwaVar.n2 + jwaVar.j2);
        vvaVar.invalidate();
    }
}
