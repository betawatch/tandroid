// default package

import android.graphics.Typeface;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class oha extends hb {
    public final /* synthetic */ pha x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oha(pha phaVar, pha phaVar2) {
        super(phaVar2);
        this.x = phaVar;
    }

    @Override // hb
    public final boolean b() {
        dia diaVar = this.x.w0;
        if (diaVar.J || !diaVar.T1) {
            return false;
        }
        return !diaVar.n1.m();
    }

    @Override // hb
    public final void e(float f, float f2, boolean z) {
        pha phaVar = this.x;
        dia diaVar = phaVar.w0;
        int i = dia.T2;
        for (int i2 = 0; i2 < diaVar.b.getChildCount(); i2++) {
            View childAt = diaVar.b.getChildAt(i2);
            if (childAt != diaVar.q1 && childAt != diaVar.v1 && childAt != diaVar.N1[1] && childAt != diaVar.x1 && childAt != diaVar.m1 && childAt != diaVar.X1 && childAt != diaVar.p1) {
                childAt.setTranslationY(f);
            }
        }
        eha ehaVar = diaVar.A1;
        diaVar.o2 = f;
        int i3 = phaVar.r0;
        if (i3 != -1) {
            if (!z) {
                f2 = 1.0f - f2;
            }
            float f3 = 1.0f - f2;
            diaVar.k2 = (int) ((phaVar.s0 * f2) + (i3 * f3));
            float f4 = ((i3 - r5) * f3) + f;
            ehaVar.setTranslationY(f4);
            if (z) {
                diaVar.B1.setTranslationY(f4);
            } else {
                diaVar.B1.setTranslationY(f4 + diaVar.A1.getPaddingTop());
            }
        } else {
            int i4 = phaVar.t0;
            if (i4 != -1) {
                float f5 = 1.0f - f2;
                diaVar.k2 = (int) ((phaVar.u0 * f2) + (i4 * f5));
                if (!z) {
                    f5 = f2;
                }
                if (z) {
                    ehaVar.setTranslationY(f - ((i4 - r5) * f2));
                } else {
                    ehaVar.setTranslationY(((r5 - i4) * f5) + f);
                }
            }
        }
        diaVar.A1.setTopGlowOffset((int) (diaVar.k2 + diaVar.o2));
        diaVar.l1.setTranslationY(diaVar.k2 + diaVar.o2);
        diaVar.L1.setTranslationY(diaVar.k2 + diaVar.o2);
        diaVar.m1.invalidate();
        diaVar.F0 = diaVar.o2;
        diaVar.c.invalidate();
        diaVar.U0();
        phaVar.invalidate();
    }

    @Override // hb
    public final void f() {
        dia diaVar = this.x.w0;
        iha ihaVar = diaVar.n1;
        if (ihaVar == null || !ihaVar.m()) {
            Typeface typeface = hl.a;
        }
        diaVar.m2 = false;
        int i = diaVar.k2;
        diaVar.l2 = i;
        diaVar.A1.setTopGlowOffset(i);
        diaVar.l1.setTranslationY(diaVar.k2);
        diaVar.L1.setTranslationY(diaVar.k2);
        diaVar.A1.setTranslationY(0.0f);
        diaVar.B1.setTranslationY(0.0f);
        diaVar.U0();
    }

    @Override // hb
    public final void g(int i, boolean z) {
        pha phaVar = this.x;
        dia diaVar = phaVar.w0;
        int i2 = diaVar.l2;
        int i3 = diaVar.k2;
        if (i2 != i3) {
            phaVar.r0 = i2;
            phaVar.s0 = i3;
            diaVar.m2 = true;
            diaVar.k2 = i2;
            i3 = i2;
        } else {
            phaVar.r0 = -1;
            i2 = -1;
        }
        int i4 = phaVar.p0;
        int i5 = phaVar.q0;
        if (i4 != i5) {
            phaVar.t0 = 0;
            phaVar.u0 = 0;
            diaVar.m2 = true;
            int i6 = i4 - i5;
            if (z) {
                phaVar.u0 = i6;
            } else {
                phaVar.u0 = 0 - i6;
                i2 = phaVar.s0;
            }
            diaVar.k2 = i2;
            i3 = i2;
        } else {
            phaVar.t0 = -1;
        }
        diaVar.A1.setTopGlowOffset((int) (diaVar.o2 + i3));
        diaVar.l1.setTranslationY(diaVar.o2 + diaVar.k2);
        diaVar.L1.setTranslationY(diaVar.o2 + diaVar.k2);
        phaVar.invalidate();
    }
}
