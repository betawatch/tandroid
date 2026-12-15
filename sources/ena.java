// default package

import android.graphics.Typeface;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ena extends kb {
    public final /* synthetic */ fna x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ena(fna fnaVar, fna fnaVar2) {
        super(fnaVar2);
        this.x = fnaVar;
    }

    @Override // kb
    public final boolean b() {
        una unaVar = this.x.h0;
        if (unaVar.I || !unaVar.P1) {
            return false;
        }
        return !unaVar.j1.o();
    }

    @Override // kb
    public final void e(float f, float f2, boolean z) {
        fna fnaVar = this.x;
        una unaVar = fnaVar.h0;
        int i = una.P2;
        for (int i2 = 0; i2 < unaVar.b.getChildCount(); i2++) {
            View childAt = unaVar.b.getChildAt(i2);
            if (childAt != unaVar.m1 && childAt != unaVar.r1 && childAt != unaVar.J1[1] && childAt != unaVar.t1 && childAt != unaVar.i1 && childAt != unaVar.T1 && childAt != unaVar.l1) {
                childAt.setTranslationY(f);
            }
        }
        uma umaVar = unaVar.w1;
        unaVar.k2 = f;
        int i3 = fnaVar.c0;
        if (i3 != -1) {
            if (!z) {
                f2 = 1.0f - f2;
            }
            float f3 = 1.0f - f2;
            unaVar.g2 = (int) ((fnaVar.d0 * f2) + (i3 * f3));
            float f4 = ((i3 - r5) * f3) + f;
            umaVar.setTranslationY(f4);
            if (z) {
                unaVar.x1.setTranslationY(f4);
            } else {
                unaVar.x1.setTranslationY(f4 + unaVar.w1.getPaddingTop());
            }
        } else {
            int i4 = fnaVar.e0;
            if (i4 != -1) {
                float f5 = 1.0f - f2;
                unaVar.g2 = (int) ((fnaVar.f0 * f2) + (i4 * f5));
                if (!z) {
                    f5 = f2;
                }
                if (z) {
                    umaVar.setTranslationY(f - ((i4 - r5) * f2));
                } else {
                    umaVar.setTranslationY(((r5 - i4) * f5) + f);
                }
            }
        }
        unaVar.w1.setTopGlowOffset((int) (unaVar.g2 + unaVar.k2));
        unaVar.h1.setTranslationY(unaVar.g2 + unaVar.k2);
        unaVar.H1.setTranslationY(unaVar.g2 + unaVar.k2);
        unaVar.i1.invalidate();
        unaVar.D0 = unaVar.k2;
        unaVar.c.invalidate();
        unaVar.O0();
        fnaVar.invalidate();
    }

    @Override // kb
    public final void f() {
        una unaVar = this.x.h0;
        yma ymaVar = unaVar.j1;
        if (ymaVar == null || !ymaVar.o()) {
            Typeface typeface = bm.a;
        }
        unaVar.i2 = false;
        int i = unaVar.g2;
        unaVar.h2 = i;
        unaVar.w1.setTopGlowOffset(i);
        unaVar.h1.setTranslationY(unaVar.g2);
        unaVar.H1.setTranslationY(unaVar.g2);
        unaVar.w1.setTranslationY(0.0f);
        unaVar.x1.setTranslationY(0.0f);
        unaVar.O0();
    }

    @Override // kb
    public final void g(boolean z) {
        fna fnaVar = this.x;
        una unaVar = fnaVar.h0;
        int i = unaVar.h2;
        int i2 = unaVar.g2;
        if (i != i2) {
            fnaVar.c0 = i;
            fnaVar.d0 = i2;
            unaVar.i2 = true;
            unaVar.g2 = i;
            i2 = i;
        } else {
            fnaVar.c0 = -1;
            i = -1;
        }
        int i3 = fnaVar.a0;
        int i4 = fnaVar.b0;
        if (i3 != i4) {
            fnaVar.e0 = 0;
            fnaVar.f0 = 0;
            unaVar.i2 = true;
            int i5 = i3 - i4;
            if (z) {
                fnaVar.f0 = i5;
            } else {
                fnaVar.f0 = 0 - i5;
                i = fnaVar.d0;
            }
            unaVar.g2 = i;
            i2 = i;
        } else {
            fnaVar.e0 = -1;
        }
        unaVar.w1.setTopGlowOffset((int) (unaVar.k2 + i2));
        unaVar.h1.setTranslationY(unaVar.k2 + unaVar.g2);
        unaVar.H1.setTranslationY(unaVar.k2 + unaVar.g2);
        fnaVar.invalidate();
    }
}
