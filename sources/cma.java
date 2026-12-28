// default package

import android.graphics.Typeface;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cma extends ib {
    public final /* synthetic */ dma x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cma(dma dmaVar, dma dmaVar2) {
        super(dmaVar2);
        this.x = dmaVar;
    }

    @Override // ib
    public final boolean b() {
        rma rmaVar = this.x.k0;
        if (rmaVar.L || !rmaVar.S1) {
            return false;
        }
        return !rmaVar.m1.o();
    }

    @Override // ib
    public final void e(float f, float f2, boolean z) {
        dma dmaVar = this.x;
        rma rmaVar = dmaVar.k0;
        int i = rma.S2;
        for (int i2 = 0; i2 < rmaVar.b.getChildCount(); i2++) {
            View childAt = rmaVar.b.getChildAt(i2);
            if (childAt != rmaVar.p1 && childAt != rmaVar.u1 && childAt != rmaVar.M1[1] && childAt != rmaVar.w1 && childAt != rmaVar.l1 && childAt != rmaVar.W1 && childAt != rmaVar.o1) {
                childAt.setTranslationY(f);
            }
        }
        sla slaVar = rmaVar.z1;
        rmaVar.n2 = f;
        int i3 = dmaVar.f0;
        if (i3 != -1) {
            if (!z) {
                f2 = 1.0f - f2;
            }
            float f3 = 1.0f - f2;
            rmaVar.j2 = (int) ((dmaVar.g0 * f2) + (i3 * f3));
            float f4 = ((i3 - r5) * f3) + f;
            slaVar.setTranslationY(f4);
            if (z) {
                rmaVar.A1.setTranslationY(f4);
            } else {
                rmaVar.A1.setTranslationY(f4 + rmaVar.z1.getPaddingTop());
            }
        } else {
            int i4 = dmaVar.h0;
            if (i4 != -1) {
                float f5 = 1.0f - f2;
                rmaVar.j2 = (int) ((dmaVar.i0 * f2) + (i4 * f5));
                if (!z) {
                    f5 = f2;
                }
                if (z) {
                    slaVar.setTranslationY(f - ((i4 - r5) * f2));
                } else {
                    slaVar.setTranslationY(((r5 - i4) * f5) + f);
                }
            }
        }
        rmaVar.z1.setTopGlowOffset((int) (rmaVar.j2 + rmaVar.n2));
        rmaVar.k1.setTranslationY(rmaVar.j2 + rmaVar.n2);
        rmaVar.K1.setTranslationY(rmaVar.j2 + rmaVar.n2);
        rmaVar.l1.invalidate();
        rmaVar.G0 = rmaVar.n2;
        rmaVar.c.invalidate();
        rmaVar.P0();
        dmaVar.invalidate();
    }

    @Override // ib
    public final void f() {
        rma rmaVar = this.x.k0;
        wla wlaVar = rmaVar.m1;
        if (wlaVar == null || !wlaVar.o()) {
            Typeface typeface = nm.a;
        }
        rmaVar.l2 = false;
        int i = rmaVar.j2;
        rmaVar.k2 = i;
        rmaVar.z1.setTopGlowOffset(i);
        rmaVar.k1.setTranslationY(rmaVar.j2);
        rmaVar.K1.setTranslationY(rmaVar.j2);
        rmaVar.z1.setTranslationY(0.0f);
        rmaVar.A1.setTranslationY(0.0f);
        rmaVar.P0();
    }

    @Override // ib
    public final void g(boolean z) {
        dma dmaVar = this.x;
        rma rmaVar = dmaVar.k0;
        int i = rmaVar.k2;
        int i2 = rmaVar.j2;
        if (i != i2) {
            dmaVar.f0 = i;
            dmaVar.g0 = i2;
            rmaVar.l2 = true;
            rmaVar.j2 = i;
            i2 = i;
        } else {
            dmaVar.f0 = -1;
            i = -1;
        }
        int i3 = dmaVar.d0;
        int i4 = dmaVar.e0;
        if (i3 != i4) {
            dmaVar.h0 = 0;
            dmaVar.i0 = 0;
            rmaVar.l2 = true;
            int i5 = i3 - i4;
            if (z) {
                dmaVar.i0 = i5;
            } else {
                dmaVar.i0 = 0 - i5;
                i = dmaVar.g0;
            }
            rmaVar.j2 = i;
            i2 = i;
        } else {
            dmaVar.h0 = -1;
        }
        rmaVar.z1.setTopGlowOffset((int) (rmaVar.n2 + i2));
        rmaVar.k1.setTranslationY(rmaVar.n2 + rmaVar.j2);
        rmaVar.K1.setTranslationY(rmaVar.n2 + rmaVar.j2);
        dmaVar.invalidate();
    }
}
