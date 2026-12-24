// default package

import android.graphics.Typeface;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class uwa extends kb {
    public final /* synthetic */ vwa x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uwa(vwa vwaVar, vwa vwaVar2) {
        super(vwaVar2);
        this.x = vwaVar;
    }

    @Override // kb
    public final boolean b() {
        jxa jxaVar = this.x.k0;
        if (jxaVar.L || !jxaVar.S1) {
            return false;
        }
        return !jxaVar.m1.o();
    }

    @Override // kb
    public final void e(float f, float f2, boolean z) {
        vwa vwaVar = this.x;
        jxa jxaVar = vwaVar.k0;
        int i = jxa.S2;
        for (int i2 = 0; i2 < jxaVar.b.getChildCount(); i2++) {
            View childAt = jxaVar.b.getChildAt(i2);
            if (childAt != jxaVar.p1 && childAt != jxaVar.u1 && childAt != jxaVar.M1[1] && childAt != jxaVar.w1 && childAt != jxaVar.l1 && childAt != jxaVar.W1 && childAt != jxaVar.o1) {
                childAt.setTranslationY(f);
            }
        }
        kwa kwaVar = jxaVar.z1;
        jxaVar.n2 = f;
        int i3 = vwaVar.f0;
        if (i3 != -1) {
            if (!z) {
                f2 = 1.0f - f2;
            }
            float f3 = 1.0f - f2;
            jxaVar.j2 = (int) ((vwaVar.g0 * f2) + (i3 * f3));
            float f4 = ((i3 - r5) * f3) + f;
            kwaVar.setTranslationY(f4);
            if (z) {
                jxaVar.A1.setTranslationY(f4);
            } else {
                jxaVar.A1.setTranslationY(f4 + jxaVar.z1.getPaddingTop());
            }
        } else {
            int i4 = vwaVar.h0;
            if (i4 != -1) {
                float f5 = 1.0f - f2;
                jxaVar.j2 = (int) ((vwaVar.i0 * f2) + (i4 * f5));
                if (!z) {
                    f5 = f2;
                }
                if (z) {
                    kwaVar.setTranslationY(f - ((i4 - r5) * f2));
                } else {
                    kwaVar.setTranslationY(((r5 - i4) * f5) + f);
                }
            }
        }
        jxaVar.z1.setTopGlowOffset((int) (jxaVar.j2 + jxaVar.n2));
        jxaVar.k1.setTranslationY(jxaVar.j2 + jxaVar.n2);
        jxaVar.K1.setTranslationY(jxaVar.j2 + jxaVar.n2);
        jxaVar.l1.invalidate();
        jxaVar.G0 = jxaVar.n2;
        jxaVar.c.invalidate();
        jxaVar.P0();
        vwaVar.invalidate();
    }

    @Override // kb
    public final void f() {
        jxa jxaVar = this.x.k0;
        owa owaVar = jxaVar.m1;
        if (owaVar == null || !owaVar.o()) {
            Typeface typeface = cn.a;
        }
        jxaVar.l2 = false;
        int i = jxaVar.j2;
        jxaVar.k2 = i;
        jxaVar.z1.setTopGlowOffset(i);
        jxaVar.k1.setTranslationY(jxaVar.j2);
        jxaVar.K1.setTranslationY(jxaVar.j2);
        jxaVar.z1.setTranslationY(0.0f);
        jxaVar.A1.setTranslationY(0.0f);
        jxaVar.P0();
    }

    @Override // kb
    public final void g(boolean z) {
        vwa vwaVar = this.x;
        jxa jxaVar = vwaVar.k0;
        int i = jxaVar.k2;
        int i2 = jxaVar.j2;
        if (i != i2) {
            vwaVar.f0 = i;
            vwaVar.g0 = i2;
            jxaVar.l2 = true;
            jxaVar.j2 = i;
            i2 = i;
        } else {
            vwaVar.f0 = -1;
            i = -1;
        }
        int i3 = vwaVar.d0;
        int i4 = vwaVar.e0;
        if (i3 != i4) {
            vwaVar.h0 = 0;
            vwaVar.i0 = 0;
            jxaVar.l2 = true;
            int i5 = i3 - i4;
            if (z) {
                vwaVar.i0 = i5;
            } else {
                vwaVar.i0 = 0 - i5;
                i = vwaVar.g0;
            }
            jxaVar.j2 = i;
            i2 = i;
        } else {
            vwaVar.h0 = -1;
        }
        jxaVar.z1.setTopGlowOffset((int) (jxaVar.n2 + i2));
        jxaVar.k1.setTranslationY(jxaVar.n2 + jxaVar.j2);
        jxaVar.K1.setTranslationY(jxaVar.n2 + jxaVar.j2);
        vwaVar.invalidate();
    }
}
