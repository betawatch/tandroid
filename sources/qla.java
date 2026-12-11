// default package

import android.graphics.Typeface;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qla extends jb {
    public final /* synthetic */ rla x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qla(rla rlaVar, rla rlaVar2) {
        super(rlaVar2);
        this.x = rlaVar;
    }

    @Override // jb
    public final boolean b() {
        gma gmaVar = this.x.g0;
        if (gmaVar.I || !gmaVar.P1) {
            return false;
        }
        return !gmaVar.j1.o();
    }

    @Override // jb
    public final void e(float f, float f2, boolean z) {
        rla rlaVar = this.x;
        gma gmaVar = rlaVar.g0;
        int i = gma.P2;
        for (int i2 = 0; i2 < gmaVar.b.getChildCount(); i2++) {
            View childAt = gmaVar.b.getChildAt(i2);
            if (childAt != gmaVar.m1 && childAt != gmaVar.r1 && childAt != gmaVar.J1[1] && childAt != gmaVar.t1 && childAt != gmaVar.i1 && childAt != gmaVar.T1 && childAt != gmaVar.l1) {
                childAt.setTranslationY(f);
            }
        }
        gla glaVar = gmaVar.w1;
        gmaVar.k2 = f;
        int i3 = rlaVar.b0;
        if (i3 != -1) {
            if (!z) {
                f2 = 1.0f - f2;
            }
            float f3 = 1.0f - f2;
            gmaVar.g2 = (int) ((rlaVar.c0 * f2) + (i3 * f3));
            float f4 = ((i3 - r5) * f3) + f;
            glaVar.setTranslationY(f4);
            if (z) {
                gmaVar.x1.setTranslationY(f4);
            } else {
                gmaVar.x1.setTranslationY(f4 + gmaVar.w1.getPaddingTop());
            }
        } else {
            int i4 = rlaVar.d0;
            if (i4 != -1) {
                float f5 = 1.0f - f2;
                gmaVar.g2 = (int) ((rlaVar.e0 * f2) + (i4 * f5));
                if (!z) {
                    f5 = f2;
                }
                if (z) {
                    glaVar.setTranslationY(f - ((i4 - r5) * f2));
                } else {
                    glaVar.setTranslationY(((r5 - i4) * f5) + f);
                }
            }
        }
        gmaVar.w1.setTopGlowOffset((int) (gmaVar.g2 + gmaVar.k2));
        gmaVar.h1.setTranslationY(gmaVar.g2 + gmaVar.k2);
        gmaVar.H1.setTranslationY(gmaVar.g2 + gmaVar.k2);
        gmaVar.i1.invalidate();
        gmaVar.D0 = gmaVar.k2;
        gmaVar.c.invalidate();
        gmaVar.O0();
        rlaVar.invalidate();
    }

    @Override // jb
    public final void f() {
        gma gmaVar = this.x.g0;
        kla klaVar = gmaVar.j1;
        if (klaVar == null || !klaVar.o()) {
            Typeface typeface = am.a;
        }
        gmaVar.i2 = false;
        int i = gmaVar.g2;
        gmaVar.h2 = i;
        gmaVar.w1.setTopGlowOffset(i);
        gmaVar.h1.setTranslationY(gmaVar.g2);
        gmaVar.H1.setTranslationY(gmaVar.g2);
        gmaVar.w1.setTranslationY(0.0f);
        gmaVar.x1.setTranslationY(0.0f);
        gmaVar.O0();
    }

    @Override // jb
    public final void g(boolean z) {
        rla rlaVar = this.x;
        gma gmaVar = rlaVar.g0;
        int i = gmaVar.h2;
        int i2 = gmaVar.g2;
        if (i != i2) {
            rlaVar.b0 = i;
            rlaVar.c0 = i2;
            gmaVar.i2 = true;
            gmaVar.g2 = i;
            i2 = i;
        } else {
            rlaVar.b0 = -1;
            i = -1;
        }
        int i3 = rlaVar.W;
        int i4 = rlaVar.a0;
        if (i3 != i4) {
            rlaVar.d0 = 0;
            rlaVar.e0 = 0;
            gmaVar.i2 = true;
            int i5 = i3 - i4;
            if (z) {
                rlaVar.e0 = i5;
            } else {
                rlaVar.e0 = 0 - i5;
                i = rlaVar.c0;
            }
            gmaVar.g2 = i;
            i2 = i;
        } else {
            rlaVar.d0 = -1;
        }
        gmaVar.w1.setTopGlowOffset((int) (gmaVar.k2 + i2));
        gmaVar.h1.setTranslationY(gmaVar.k2 + gmaVar.g2);
        gmaVar.H1.setTranslationY(gmaVar.k2 + gmaVar.g2);
        rlaVar.invalidate();
    }
}
