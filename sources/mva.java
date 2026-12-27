// default package

import android.graphics.Typeface;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mva extends kb {
    public final /* synthetic */ nva x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mva(nva nvaVar, nva nvaVar2) {
        super(nvaVar2);
        this.x = nvaVar;
    }

    @Override // kb
    public final boolean b() {
        bwa bwaVar = this.x.k0;
        if (bwaVar.L || !bwaVar.S1) {
            return false;
        }
        return !bwaVar.m1.o();
    }

    @Override // kb
    public final void e(float f, float f2, boolean z) {
        nva nvaVar = this.x;
        bwa bwaVar = nvaVar.k0;
        int i = bwa.S2;
        for (int i2 = 0; i2 < bwaVar.b.getChildCount(); i2++) {
            View childAt = bwaVar.b.getChildAt(i2);
            if (childAt != bwaVar.p1 && childAt != bwaVar.u1 && childAt != bwaVar.M1[1] && childAt != bwaVar.w1 && childAt != bwaVar.l1 && childAt != bwaVar.W1 && childAt != bwaVar.o1) {
                childAt.setTranslationY(f);
            }
        }
        cva cvaVar = bwaVar.z1;
        bwaVar.n2 = f;
        int i3 = nvaVar.f0;
        if (i3 != -1) {
            if (!z) {
                f2 = 1.0f - f2;
            }
            float f3 = 1.0f - f2;
            bwaVar.j2 = (int) ((nvaVar.g0 * f2) + (i3 * f3));
            float f4 = ((i3 - r5) * f3) + f;
            cvaVar.setTranslationY(f4);
            if (z) {
                bwaVar.A1.setTranslationY(f4);
            } else {
                bwaVar.A1.setTranslationY(f4 + bwaVar.z1.getPaddingTop());
            }
        } else {
            int i4 = nvaVar.h0;
            if (i4 != -1) {
                float f5 = 1.0f - f2;
                bwaVar.j2 = (int) ((nvaVar.i0 * f2) + (i4 * f5));
                if (!z) {
                    f5 = f2;
                }
                if (z) {
                    cvaVar.setTranslationY(f - ((i4 - r5) * f2));
                } else {
                    cvaVar.setTranslationY(((r5 - i4) * f5) + f);
                }
            }
        }
        bwaVar.z1.setTopGlowOffset((int) (bwaVar.j2 + bwaVar.n2));
        bwaVar.k1.setTranslationY(bwaVar.j2 + bwaVar.n2);
        bwaVar.K1.setTranslationY(bwaVar.j2 + bwaVar.n2);
        bwaVar.l1.invalidate();
        bwaVar.G0 = bwaVar.n2;
        bwaVar.c.invalidate();
        bwaVar.P0();
        nvaVar.invalidate();
    }

    @Override // kb
    public final void f() {
        bwa bwaVar = this.x.k0;
        gva gvaVar = bwaVar.m1;
        if (gvaVar == null || !gvaVar.o()) {
            Typeface typeface = an.a;
        }
        bwaVar.l2 = false;
        int i = bwaVar.j2;
        bwaVar.k2 = i;
        bwaVar.z1.setTopGlowOffset(i);
        bwaVar.k1.setTranslationY(bwaVar.j2);
        bwaVar.K1.setTranslationY(bwaVar.j2);
        bwaVar.z1.setTranslationY(0.0f);
        bwaVar.A1.setTranslationY(0.0f);
        bwaVar.P0();
    }

    @Override // kb
    public final void g(boolean z) {
        nva nvaVar = this.x;
        bwa bwaVar = nvaVar.k0;
        int i = bwaVar.k2;
        int i2 = bwaVar.j2;
        if (i != i2) {
            nvaVar.f0 = i;
            nvaVar.g0 = i2;
            bwaVar.l2 = true;
            bwaVar.j2 = i;
            i2 = i;
        } else {
            nvaVar.f0 = -1;
            i = -1;
        }
        int i3 = nvaVar.d0;
        int i4 = nvaVar.e0;
        if (i3 != i4) {
            nvaVar.h0 = 0;
            nvaVar.i0 = 0;
            bwaVar.l2 = true;
            int i5 = i3 - i4;
            if (z) {
                nvaVar.i0 = i5;
            } else {
                nvaVar.i0 = 0 - i5;
                i = nvaVar.g0;
            }
            bwaVar.j2 = i;
            i2 = i;
        } else {
            nvaVar.h0 = -1;
        }
        bwaVar.z1.setTopGlowOffset((int) (bwaVar.n2 + i2));
        bwaVar.k1.setTranslationY(bwaVar.n2 + bwaVar.j2);
        bwaVar.K1.setTranslationY(bwaVar.n2 + bwaVar.j2);
        nvaVar.invalidate();
    }
}
