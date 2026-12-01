// default package

import android.graphics.Typeface;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class uia extends gb {
    public final /* synthetic */ via x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uia(via viaVar, via viaVar2) {
        super(viaVar2);
        this.x = viaVar;
    }

    @Override // gb
    public final boolean b() {
        jja jjaVar = this.x.w0;
        if (jjaVar.I || !jjaVar.P1) {
            return false;
        }
        return !jjaVar.j1.o();
    }

    @Override // gb
    public final void e(float f, float f2, boolean z) {
        via viaVar = this.x;
        jja jjaVar = viaVar.w0;
        int i = jja.P2;
        for (int i2 = 0; i2 < jjaVar.b.getChildCount(); i2++) {
            View childAt = jjaVar.b.getChildAt(i2);
            if (childAt != jjaVar.m1 && childAt != jjaVar.r1 && childAt != jjaVar.J1[1] && childAt != jjaVar.t1 && childAt != jjaVar.i1 && childAt != jjaVar.T1 && childAt != jjaVar.l1) {
                childAt.setTranslationY(f);
            }
        }
        jia jiaVar = jjaVar.w1;
        jjaVar.k2 = f;
        int i3 = viaVar.r0;
        if (i3 != -1) {
            if (!z) {
                f2 = 1.0f - f2;
            }
            float f3 = 1.0f - f2;
            jjaVar.g2 = (int) ((viaVar.s0 * f2) + (i3 * f3));
            float f4 = ((i3 - r5) * f3) + f;
            jiaVar.setTranslationY(f4);
            if (z) {
                jjaVar.x1.setTranslationY(f4);
            } else {
                jjaVar.x1.setTranslationY(f4 + jjaVar.w1.getPaddingTop());
            }
        } else {
            int i4 = viaVar.t0;
            if (i4 != -1) {
                float f5 = 1.0f - f2;
                jjaVar.g2 = (int) ((viaVar.u0 * f2) + (i4 * f5));
                if (!z) {
                    f5 = f2;
                }
                if (z) {
                    jiaVar.setTranslationY(f - ((i4 - r5) * f2));
                } else {
                    jiaVar.setTranslationY(((r5 - i4) * f5) + f);
                }
            }
        }
        jjaVar.w1.setTopGlowOffset((int) (jjaVar.g2 + jjaVar.k2));
        jjaVar.h1.setTranslationY(jjaVar.g2 + jjaVar.k2);
        jjaVar.H1.setTranslationY(jjaVar.g2 + jjaVar.k2);
        jjaVar.i1.invalidate();
        jjaVar.D0 = jjaVar.k2;
        jjaVar.c.invalidate();
        jjaVar.O0();
        viaVar.invalidate();
    }

    @Override // gb
    public final void f() {
        jja jjaVar = this.x.w0;
        oia oiaVar = jjaVar.j1;
        if (oiaVar == null || !oiaVar.o()) {
            Typeface typeface = gl.a;
        }
        jjaVar.i2 = false;
        int i = jjaVar.g2;
        jjaVar.h2 = i;
        jjaVar.w1.setTopGlowOffset(i);
        jjaVar.h1.setTranslationY(jjaVar.g2);
        jjaVar.H1.setTranslationY(jjaVar.g2);
        jjaVar.w1.setTranslationY(0.0f);
        jjaVar.x1.setTranslationY(0.0f);
        jjaVar.O0();
    }

    @Override // gb
    public final void g(boolean z) {
        via viaVar = this.x;
        jja jjaVar = viaVar.w0;
        int i = jjaVar.h2;
        int i2 = jjaVar.g2;
        if (i != i2) {
            viaVar.r0 = i;
            viaVar.s0 = i2;
            jjaVar.i2 = true;
            jjaVar.g2 = i;
            i2 = i;
        } else {
            viaVar.r0 = -1;
            i = -1;
        }
        int i3 = viaVar.p0;
        int i4 = viaVar.q0;
        if (i3 != i4) {
            viaVar.t0 = 0;
            viaVar.u0 = 0;
            jjaVar.i2 = true;
            int i5 = i3 - i4;
            if (z) {
                viaVar.u0 = i5;
            } else {
                viaVar.u0 = 0 - i5;
                i = viaVar.s0;
            }
            jjaVar.g2 = i;
            i2 = i;
        } else {
            viaVar.t0 = -1;
        }
        jjaVar.w1.setTopGlowOffset((int) (jjaVar.k2 + i2));
        jjaVar.h1.setTranslationY(jjaVar.k2 + jjaVar.g2);
        jjaVar.H1.setTranslationY(jjaVar.k2 + jjaVar.g2);
        viaVar.invalidate();
    }
}
