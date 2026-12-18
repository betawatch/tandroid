// default package

import android.graphics.Typeface;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class eva extends kb {
    public final /* synthetic */ fva x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eva(fva fvaVar, fva fvaVar2) {
        super(fvaVar2);
        this.x = fvaVar;
    }

    @Override // kb
    public final boolean b() {
        tva tvaVar = this.x.k0;
        if (tvaVar.L || !tvaVar.S1) {
            return false;
        }
        return !tvaVar.m1.o();
    }

    @Override // kb
    public final void e(float f, float f2, boolean z) {
        fva fvaVar = this.x;
        tva tvaVar = fvaVar.k0;
        int i = tva.S2;
        for (int i2 = 0; i2 < tvaVar.b.getChildCount(); i2++) {
            View childAt = tvaVar.b.getChildAt(i2);
            if (childAt != tvaVar.p1 && childAt != tvaVar.u1 && childAt != tvaVar.M1[1] && childAt != tvaVar.w1 && childAt != tvaVar.l1 && childAt != tvaVar.W1 && childAt != tvaVar.o1) {
                childAt.setTranslationY(f);
            }
        }
        uua uuaVar = tvaVar.z1;
        tvaVar.n2 = f;
        int i3 = fvaVar.f0;
        if (i3 != -1) {
            if (!z) {
                f2 = 1.0f - f2;
            }
            float f3 = 1.0f - f2;
            tvaVar.j2 = (int) ((fvaVar.g0 * f2) + (i3 * f3));
            float f4 = ((i3 - r5) * f3) + f;
            uuaVar.setTranslationY(f4);
            if (z) {
                tvaVar.A1.setTranslationY(f4);
            } else {
                tvaVar.A1.setTranslationY(f4 + tvaVar.z1.getPaddingTop());
            }
        } else {
            int i4 = fvaVar.h0;
            if (i4 != -1) {
                float f5 = 1.0f - f2;
                tvaVar.j2 = (int) ((fvaVar.i0 * f2) + (i4 * f5));
                if (!z) {
                    f5 = f2;
                }
                if (z) {
                    uuaVar.setTranslationY(f - ((i4 - r5) * f2));
                } else {
                    uuaVar.setTranslationY(((r5 - i4) * f5) + f);
                }
            }
        }
        tvaVar.z1.setTopGlowOffset((int) (tvaVar.j2 + tvaVar.n2));
        tvaVar.k1.setTranslationY(tvaVar.j2 + tvaVar.n2);
        tvaVar.K1.setTranslationY(tvaVar.j2 + tvaVar.n2);
        tvaVar.l1.invalidate();
        tvaVar.G0 = tvaVar.n2;
        tvaVar.c.invalidate();
        tvaVar.O0();
        fvaVar.invalidate();
    }

    @Override // kb
    public final void f() {
        tva tvaVar = this.x.k0;
        yua yuaVar = tvaVar.m1;
        if (yuaVar == null || !yuaVar.o()) {
            Typeface typeface = cm.a;
        }
        tvaVar.l2 = false;
        int i = tvaVar.j2;
        tvaVar.k2 = i;
        tvaVar.z1.setTopGlowOffset(i);
        tvaVar.k1.setTranslationY(tvaVar.j2);
        tvaVar.K1.setTranslationY(tvaVar.j2);
        tvaVar.z1.setTranslationY(0.0f);
        tvaVar.A1.setTranslationY(0.0f);
        tvaVar.O0();
    }

    @Override // kb
    public final void g(boolean z) {
        fva fvaVar = this.x;
        tva tvaVar = fvaVar.k0;
        int i = tvaVar.k2;
        int i2 = tvaVar.j2;
        if (i != i2) {
            fvaVar.f0 = i;
            fvaVar.g0 = i2;
            tvaVar.l2 = true;
            tvaVar.j2 = i;
            i2 = i;
        } else {
            fvaVar.f0 = -1;
            i = -1;
        }
        int i3 = fvaVar.d0;
        int i4 = fvaVar.e0;
        if (i3 != i4) {
            fvaVar.h0 = 0;
            fvaVar.i0 = 0;
            tvaVar.l2 = true;
            int i5 = i3 - i4;
            if (z) {
                fvaVar.i0 = i5;
            } else {
                fvaVar.i0 = 0 - i5;
                i = fvaVar.g0;
            }
            tvaVar.j2 = i;
            i2 = i;
        } else {
            fvaVar.h0 = -1;
        }
        tvaVar.z1.setTopGlowOffset((int) (tvaVar.n2 + i2));
        tvaVar.k1.setTranslationY(tvaVar.n2 + tvaVar.j2);
        tvaVar.K1.setTranslationY(tvaVar.n2 + tvaVar.j2);
        fvaVar.invalidate();
    }
}
