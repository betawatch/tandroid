// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ii1 extends FrameLayout implements tue {
    public kpa a;
    public ore b;
    public cn c;
    public wue d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = ave.u0(ave.l8[i2], this.d);
        } else {
            gg7 w1 = gg7.w1(i);
            a01 a01Var = z ? w1.K3 : w1.L3;
            b(a01Var != null ? a01Var.g(i2) : null);
        }
        invalidate();
    }

    public final void b(wf7 wf7Var) {
        wue wueVar = this.d;
        if (wf7Var != null) {
            this.f = wf7Var.e(0, wueVar);
            return;
        }
        int i = ave.m8;
        if (pm.B(ave.u0(i, wueVar)) > 0.8f) {
            this.f = ave.u0(ave.h6, wueVar);
        } else if (pm.B(ave.u0(i, wueVar)) < 0.2f) {
            this.f = ave.q1(0.5f, ave.u0(ave.u8, wueVar));
        } else {
            this.f = ave.s(ave.u0(ave.X5, wueVar), ave.q1(0.7f, w98.H0(ave.u0(i, wueVar))));
        }
    }

    public final void c(long j, boolean z, boolean z2) {
        cn cnVar = this.c;
        if (j == 0) {
            cnVar.g(null, z2);
            if (this.b == null) {
                this.b = new ore(rf6.M0(2131752236, null), 16.0f, null);
            }
        } else {
            cnVar.j(j, z2);
            this.b = null;
        }
        cnVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        cn cnVar = this.c;
        if (document == null) {
            cnVar.g(null, false);
            if (this.b == null) {
                this.b = new ore(rf6.M0(2131752236, null), 16.0f, null);
            }
        } else {
            cnVar.i(document, false);
            this.b = null;
        }
        cnVar.m(false, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        wue wueVar = this.d;
        super.dispatchDraw(canvas);
        f();
        cn cnVar = this.c;
        cnVar.k(Integer.valueOf(this.f));
        ore oreVar = this.b;
        if (oreVar != null) {
            canvas2 = canvas;
            oreVar.c((getMeasuredWidth() - this.b.j()) - pm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, ave.u0(ave.k6, wueVar), canvas2);
        } else {
            canvas2 = canvas;
            cnVar.draw(canvas2);
        }
        if (this.e) {
            Paint c = wueVar != null ? wueVar.c("paintDivider") : ave.h0;
            if (c != null) {
                canvas2.drawLine(rf6.a0 ? 0.0f : pm.M(23.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (rf6.a0 ? pm.M(23.0f) : 0), getMeasuredHeight() - 1, c);
            }
        }
    }

    public final void e(int i) {
        kpa kpaVar = this.a;
        if (i <= 0) {
            kpaVar.i(null);
            return;
        }
        kpaVar.i(new sd(i, this.d, getContext(), false));
        kpaVar.setDrawablePadding(pm.M(6.0f));
    }

    public final void f() {
        cn cnVar = this.c;
        cnVar.setBounds((getWidth() - cnVar.s) - pm.M(21.0f), (getHeight() - cnVar.s) / 2, getWidth() - pm.M(21.0f), (getHeight() + cnVar.s) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), TLObject.FLAG_30));
    }

    @Override // tue
    public final void updateColors() {
        kpa kpaVar = this.a;
        if (kpaVar != null) {
            kpaVar.setTextColor(ave.u0(ave.A6, this.d));
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
