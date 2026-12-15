// default package

import android.graphics.Typeface;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class dna extends kb {
    public final /* synthetic */ ena x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dna(ena enaVar, ena enaVar2) {
        super(enaVar2);
        this.x = enaVar;
    }

    @Override // kb
    public final boolean b() {
        tna tnaVar = this.x.h0;
        if (tnaVar.I || !tnaVar.P1) {
            return false;
        }
        return !tnaVar.j1.o();
    }

    @Override // kb
    public final void e(float f, float f2, boolean z) {
        ena enaVar = this.x;
        tna tnaVar = enaVar.h0;
        int i = tna.P2;
        for (int i2 = 0; i2 < tnaVar.b.getChildCount(); i2++) {
            View childAt = tnaVar.b.getChildAt(i2);
            if (childAt != tnaVar.m1 && childAt != tnaVar.r1 && childAt != tnaVar.J1[1] && childAt != tnaVar.t1 && childAt != tnaVar.i1 && childAt != tnaVar.T1 && childAt != tnaVar.l1) {
                childAt.setTranslationY(f);
            }
        }
        tma tmaVar = tnaVar.w1;
        tnaVar.k2 = f;
        int i3 = enaVar.c0;
        if (i3 != -1) {
            if (!z) {
                f2 = 1.0f - f2;
            }
            float f3 = 1.0f - f2;
            tnaVar.g2 = (int) ((enaVar.d0 * f2) + (i3 * f3));
            float f4 = ((i3 - r5) * f3) + f;
            tmaVar.setTranslationY(f4);
            if (z) {
                tnaVar.x1.setTranslationY(f4);
            } else {
                tnaVar.x1.setTranslationY(f4 + tnaVar.w1.getPaddingTop());
            }
        } else {
            int i4 = enaVar.e0;
            if (i4 != -1) {
                float f5 = 1.0f - f2;
                tnaVar.g2 = (int) ((enaVar.f0 * f2) + (i4 * f5));
                if (!z) {
                    f5 = f2;
                }
                if (z) {
                    tmaVar.setTranslationY(f - ((i4 - r5) * f2));
                } else {
                    tmaVar.setTranslationY(((r5 - i4) * f5) + f);
                }
            }
        }
        tnaVar.w1.setTopGlowOffset((int) (tnaVar.g2 + tnaVar.k2));
        tnaVar.h1.setTranslationY(tnaVar.g2 + tnaVar.k2);
        tnaVar.H1.setTranslationY(tnaVar.g2 + tnaVar.k2);
        tnaVar.i1.invalidate();
        tnaVar.D0 = tnaVar.k2;
        tnaVar.c.invalidate();
        tnaVar.O0();
        enaVar.invalidate();
    }

    @Override // kb
    public final void f() {
        tna tnaVar = this.x.h0;
        xma xmaVar = tnaVar.j1;
        if (xmaVar == null || !xmaVar.o()) {
            Typeface typeface = bm.a;
        }
        tnaVar.i2 = false;
        int i = tnaVar.g2;
        tnaVar.h2 = i;
        tnaVar.w1.setTopGlowOffset(i);
        tnaVar.h1.setTranslationY(tnaVar.g2);
        tnaVar.H1.setTranslationY(tnaVar.g2);
        tnaVar.w1.setTranslationY(0.0f);
        tnaVar.x1.setTranslationY(0.0f);
        tnaVar.O0();
    }

    @Override // kb
    public final void g(boolean z) {
        ena enaVar = this.x;
        tna tnaVar = enaVar.h0;
        int i = tnaVar.h2;
        int i2 = tnaVar.g2;
        if (i != i2) {
            enaVar.c0 = i;
            enaVar.d0 = i2;
            tnaVar.i2 = true;
            tnaVar.g2 = i;
            i2 = i;
        } else {
            enaVar.c0 = -1;
            i = -1;
        }
        int i3 = enaVar.a0;
        int i4 = enaVar.b0;
        if (i3 != i4) {
            enaVar.e0 = 0;
            enaVar.f0 = 0;
            tnaVar.i2 = true;
            int i5 = i3 - i4;
            if (z) {
                enaVar.f0 = i5;
            } else {
                enaVar.f0 = 0 - i5;
                i = enaVar.d0;
            }
            tnaVar.g2 = i;
            i2 = i;
        } else {
            enaVar.e0 = -1;
        }
        tnaVar.w1.setTopGlowOffset((int) (tnaVar.k2 + i2));
        tnaVar.h1.setTranslationY(tnaVar.k2 + tnaVar.g2);
        tnaVar.H1.setTranslationY(tnaVar.k2 + tnaVar.g2);
        enaVar.invalidate();
    }
}
