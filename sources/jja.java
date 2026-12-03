// default package

import android.graphics.Typeface;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jja extends hb {
    public final /* synthetic */ kja x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jja(kja kjaVar, kja kjaVar2) {
        super(kjaVar2);
        this.x = kjaVar;
    }

    @Override // hb
    public final boolean b() {
        yja yjaVar = this.x.A0;
        if (yjaVar.I || !yjaVar.P1) {
            return false;
        }
        return !yjaVar.j1.o();
    }

    @Override // hb
    public final void e(float f, float f2, boolean z) {
        kja kjaVar = this.x;
        yja yjaVar = kjaVar.A0;
        int i = yja.P2;
        for (int i2 = 0; i2 < yjaVar.b.getChildCount(); i2++) {
            View childAt = yjaVar.b.getChildAt(i2);
            if (childAt != yjaVar.m1 && childAt != yjaVar.r1 && childAt != yjaVar.J1[1] && childAt != yjaVar.t1 && childAt != yjaVar.i1 && childAt != yjaVar.T1 && childAt != yjaVar.l1) {
                childAt.setTranslationY(f);
            }
        }
        yia yiaVar = yjaVar.w1;
        yjaVar.k2 = f;
        int i3 = kjaVar.v0;
        if (i3 != -1) {
            if (!z) {
                f2 = 1.0f - f2;
            }
            float f3 = 1.0f - f2;
            yjaVar.g2 = (int) ((kjaVar.w0 * f2) + (i3 * f3));
            float f4 = ((i3 - r5) * f3) + f;
            yiaVar.setTranslationY(f4);
            if (z) {
                yjaVar.x1.setTranslationY(f4);
            } else {
                yjaVar.x1.setTranslationY(f4 + yjaVar.w1.getPaddingTop());
            }
        } else {
            int i4 = kjaVar.x0;
            if (i4 != -1) {
                float f5 = 1.0f - f2;
                yjaVar.g2 = (int) ((kjaVar.y0 * f2) + (i4 * f5));
                if (!z) {
                    f5 = f2;
                }
                if (z) {
                    yiaVar.setTranslationY(f - ((i4 - r5) * f2));
                } else {
                    yiaVar.setTranslationY(((r5 - i4) * f5) + f);
                }
            }
        }
        yjaVar.w1.setTopGlowOffset((int) (yjaVar.g2 + yjaVar.k2));
        yjaVar.h1.setTranslationY(yjaVar.g2 + yjaVar.k2);
        yjaVar.H1.setTranslationY(yjaVar.g2 + yjaVar.k2);
        yjaVar.i1.invalidate();
        yjaVar.D0 = yjaVar.k2;
        yjaVar.c.invalidate();
        yjaVar.O0();
        kjaVar.invalidate();
    }

    @Override // hb
    public final void f() {
        yja yjaVar = this.x.A0;
        dja djaVar = yjaVar.j1;
        if (djaVar == null || !djaVar.o()) {
            Typeface typeface = ol.a;
        }
        yjaVar.i2 = false;
        int i = yjaVar.g2;
        yjaVar.h2 = i;
        yjaVar.w1.setTopGlowOffset(i);
        yjaVar.h1.setTranslationY(yjaVar.g2);
        yjaVar.H1.setTranslationY(yjaVar.g2);
        yjaVar.w1.setTranslationY(0.0f);
        yjaVar.x1.setTranslationY(0.0f);
        yjaVar.O0();
    }

    @Override // hb
    public final void g(boolean z) {
        kja kjaVar = this.x;
        yja yjaVar = kjaVar.A0;
        int i = yjaVar.h2;
        int i2 = yjaVar.g2;
        if (i != i2) {
            kjaVar.v0 = i;
            kjaVar.w0 = i2;
            yjaVar.i2 = true;
            yjaVar.g2 = i;
            i2 = i;
        } else {
            kjaVar.v0 = -1;
            i = -1;
        }
        int i3 = kjaVar.t0;
        int i4 = kjaVar.u0;
        if (i3 != i4) {
            kjaVar.x0 = 0;
            kjaVar.y0 = 0;
            yjaVar.i2 = true;
            int i5 = i3 - i4;
            if (z) {
                kjaVar.y0 = i5;
            } else {
                kjaVar.y0 = 0 - i5;
                i = kjaVar.w0;
            }
            yjaVar.g2 = i;
            i2 = i;
        } else {
            kjaVar.x0 = -1;
        }
        yjaVar.w1.setTopGlowOffset((int) (yjaVar.k2 + i2));
        yjaVar.h1.setTranslationY(yjaVar.k2 + yjaVar.g2);
        yjaVar.H1.setTranslationY(yjaVar.k2 + yjaVar.g2);
        kjaVar.invalidate();
    }
}
