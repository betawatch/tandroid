// default package

import android.graphics.Typeface;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bla extends jb {
    public final /* synthetic */ cla x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bla(cla claVar, cla claVar2) {
        super(claVar2);
        this.x = claVar;
    }

    @Override // jb
    public final boolean b() {
        qla qlaVar = this.x.g0;
        if (qlaVar.I || !qlaVar.P1) {
            return false;
        }
        return !qlaVar.j1.o();
    }

    @Override // jb
    public final void e(float f, float f2, boolean z) {
        cla claVar = this.x;
        qla qlaVar = claVar.g0;
        int i = qla.P2;
        for (int i2 = 0; i2 < qlaVar.b.getChildCount(); i2++) {
            View childAt = qlaVar.b.getChildAt(i2);
            if (childAt != qlaVar.m1 && childAt != qlaVar.r1 && childAt != qlaVar.J1[1] && childAt != qlaVar.t1 && childAt != qlaVar.i1 && childAt != qlaVar.T1 && childAt != qlaVar.l1) {
                childAt.setTranslationY(f);
            }
        }
        rka rkaVar = qlaVar.w1;
        qlaVar.k2 = f;
        int i3 = claVar.b0;
        if (i3 != -1) {
            if (!z) {
                f2 = 1.0f - f2;
            }
            float f3 = 1.0f - f2;
            qlaVar.g2 = (int) ((claVar.c0 * f2) + (i3 * f3));
            float f4 = ((i3 - r5) * f3) + f;
            rkaVar.setTranslationY(f4);
            if (z) {
                qlaVar.x1.setTranslationY(f4);
            } else {
                qlaVar.x1.setTranslationY(f4 + qlaVar.w1.getPaddingTop());
            }
        } else {
            int i4 = claVar.d0;
            if (i4 != -1) {
                float f5 = 1.0f - f2;
                qlaVar.g2 = (int) ((claVar.e0 * f2) + (i4 * f5));
                if (!z) {
                    f5 = f2;
                }
                if (z) {
                    rkaVar.setTranslationY(f - ((i4 - r5) * f2));
                } else {
                    rkaVar.setTranslationY(((r5 - i4) * f5) + f);
                }
            }
        }
        qlaVar.w1.setTopGlowOffset((int) (qlaVar.g2 + qlaVar.k2));
        qlaVar.h1.setTranslationY(qlaVar.g2 + qlaVar.k2);
        qlaVar.H1.setTranslationY(qlaVar.g2 + qlaVar.k2);
        qlaVar.i1.invalidate();
        qlaVar.D0 = qlaVar.k2;
        qlaVar.c.invalidate();
        qlaVar.O0();
        claVar.invalidate();
    }

    @Override // jb
    public final void f() {
        qla qlaVar = this.x.g0;
        vka vkaVar = qlaVar.j1;
        if (vkaVar == null || !vkaVar.o()) {
            Typeface typeface = ul.a;
        }
        qlaVar.i2 = false;
        int i = qlaVar.g2;
        qlaVar.h2 = i;
        qlaVar.w1.setTopGlowOffset(i);
        qlaVar.h1.setTranslationY(qlaVar.g2);
        qlaVar.H1.setTranslationY(qlaVar.g2);
        qlaVar.w1.setTranslationY(0.0f);
        qlaVar.x1.setTranslationY(0.0f);
        qlaVar.O0();
    }

    @Override // jb
    public final void g(boolean z) {
        cla claVar = this.x;
        qla qlaVar = claVar.g0;
        int i = qlaVar.h2;
        int i2 = qlaVar.g2;
        if (i != i2) {
            claVar.b0 = i;
            claVar.c0 = i2;
            qlaVar.i2 = true;
            qlaVar.g2 = i;
            i2 = i;
        } else {
            claVar.b0 = -1;
            i = -1;
        }
        int i3 = claVar.W;
        int i4 = claVar.a0;
        if (i3 != i4) {
            claVar.d0 = 0;
            claVar.e0 = 0;
            qlaVar.i2 = true;
            int i5 = i3 - i4;
            if (z) {
                claVar.e0 = i5;
            } else {
                claVar.e0 = 0 - i5;
                i = claVar.c0;
            }
            qlaVar.g2 = i;
            i2 = i;
        } else {
            claVar.d0 = -1;
        }
        qlaVar.w1.setTopGlowOffset((int) (qlaVar.k2 + i2));
        qlaVar.h1.setTranslationY(qlaVar.k2 + qlaVar.g2);
        qlaVar.H1.setTranslationY(qlaVar.k2 + qlaVar.g2);
        claVar.invalidate();
    }
}
