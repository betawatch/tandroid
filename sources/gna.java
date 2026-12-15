// default package

import android.graphics.Typeface;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class gna extends kb {
    public final /* synthetic */ hna x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gna(hna hnaVar, hna hnaVar2) {
        super(hnaVar2);
        this.x = hnaVar;
    }

    @Override // kb
    public final boolean b() {
        wna wnaVar = this.x.h0;
        if (wnaVar.I || !wnaVar.P1) {
            return false;
        }
        return !wnaVar.j1.o();
    }

    @Override // kb
    public final void e(float f, float f2, boolean z) {
        hna hnaVar = this.x;
        wna wnaVar = hnaVar.h0;
        int i = wna.P2;
        for (int i2 = 0; i2 < wnaVar.b.getChildCount(); i2++) {
            View childAt = wnaVar.b.getChildAt(i2);
            if (childAt != wnaVar.m1 && childAt != wnaVar.r1 && childAt != wnaVar.J1[1] && childAt != wnaVar.t1 && childAt != wnaVar.i1 && childAt != wnaVar.T1 && childAt != wnaVar.l1) {
                childAt.setTranslationY(f);
            }
        }
        wma wmaVar = wnaVar.w1;
        wnaVar.k2 = f;
        int i3 = hnaVar.c0;
        if (i3 != -1) {
            if (!z) {
                f2 = 1.0f - f2;
            }
            float f3 = 1.0f - f2;
            wnaVar.g2 = (int) ((hnaVar.d0 * f2) + (i3 * f3));
            float f4 = ((i3 - r5) * f3) + f;
            wmaVar.setTranslationY(f4);
            if (z) {
                wnaVar.x1.setTranslationY(f4);
            } else {
                wnaVar.x1.setTranslationY(f4 + wnaVar.w1.getPaddingTop());
            }
        } else {
            int i4 = hnaVar.e0;
            if (i4 != -1) {
                float f5 = 1.0f - f2;
                wnaVar.g2 = (int) ((hnaVar.f0 * f2) + (i4 * f5));
                if (!z) {
                    f5 = f2;
                }
                if (z) {
                    wmaVar.setTranslationY(f - ((i4 - r5) * f2));
                } else {
                    wmaVar.setTranslationY(((r5 - i4) * f5) + f);
                }
            }
        }
        wnaVar.w1.setTopGlowOffset((int) (wnaVar.g2 + wnaVar.k2));
        wnaVar.h1.setTranslationY(wnaVar.g2 + wnaVar.k2);
        wnaVar.H1.setTranslationY(wnaVar.g2 + wnaVar.k2);
        wnaVar.i1.invalidate();
        wnaVar.D0 = wnaVar.k2;
        wnaVar.c.invalidate();
        wnaVar.O0();
        hnaVar.invalidate();
    }

    @Override // kb
    public final void f() {
        wna wnaVar = this.x.h0;
        ana anaVar = wnaVar.j1;
        if (anaVar == null || !anaVar.o()) {
            Typeface typeface = bm.a;
        }
        wnaVar.i2 = false;
        int i = wnaVar.g2;
        wnaVar.h2 = i;
        wnaVar.w1.setTopGlowOffset(i);
        wnaVar.h1.setTranslationY(wnaVar.g2);
        wnaVar.H1.setTranslationY(wnaVar.g2);
        wnaVar.w1.setTranslationY(0.0f);
        wnaVar.x1.setTranslationY(0.0f);
        wnaVar.O0();
    }

    @Override // kb
    public final void g(boolean z) {
        hna hnaVar = this.x;
        wna wnaVar = hnaVar.h0;
        int i = wnaVar.h2;
        int i2 = wnaVar.g2;
        if (i != i2) {
            hnaVar.c0 = i;
            hnaVar.d0 = i2;
            wnaVar.i2 = true;
            wnaVar.g2 = i;
            i2 = i;
        } else {
            hnaVar.c0 = -1;
            i = -1;
        }
        int i3 = hnaVar.a0;
        int i4 = hnaVar.b0;
        if (i3 != i4) {
            hnaVar.e0 = 0;
            hnaVar.f0 = 0;
            wnaVar.i2 = true;
            int i5 = i3 - i4;
            if (z) {
                hnaVar.f0 = i5;
            } else {
                hnaVar.f0 = 0 - i5;
                i = hnaVar.d0;
            }
            wnaVar.g2 = i;
            i2 = i;
        } else {
            hnaVar.e0 = -1;
        }
        wnaVar.w1.setTopGlowOffset((int) (wnaVar.k2 + i2));
        wnaVar.h1.setTranslationY(wnaVar.k2 + wnaVar.g2);
        wnaVar.H1.setTranslationY(wnaVar.k2 + wnaVar.g2);
        hnaVar.invalidate();
    }
}
