// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ik1 extends FrameLayout implements hrd {
    public i5b a;
    public eod b;
    public nn c;
    public krd d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = ord.u0(ord.l8[i2], this.d);
        } else {
            kq7 w1 = kq7.w1(i);
            bq7 bq7Var = z ? w1.K3 : w1.L3;
            b(bq7Var != null ? bq7Var.d(i2) : null);
        }
        invalidate();
    }

    public final void b(aq7 aq7Var) {
        krd krdVar = this.d;
        if (aq7Var != null) {
            this.f = aq7Var.e(0, krdVar);
            return;
        }
        int i = ord.m8;
        if (an.B(ord.u0(i, krdVar)) > 0.8f) {
            this.f = ord.u0(ord.h6, krdVar);
        } else if (an.B(ord.u0(i, krdVar)) < 0.2f) {
            this.f = ord.q1(0.5f, ord.u0(ord.u8, krdVar));
        } else {
            this.f = ord.s(ord.u0(ord.X5, krdVar), ord.q1(0.7f, yk8.H0(ord.u0(i, krdVar))));
        }
    }

    public final void c(long j, boolean z, boolean z2) {
        nn nnVar = this.c;
        if (j == 0) {
            nnVar.g(null, z2);
            if (this.b == null) {
                this.b = new eod(qo6.M0(2131752236, null), 16.0f, null);
            }
        } else {
            nnVar.j(j, z2);
            this.b = null;
        }
        nnVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        nn nnVar = this.c;
        if (document == null) {
            nnVar.g(null, false);
            if (this.b == null) {
                this.b = new eod(qo6.M0(2131752236, null), 16.0f, null);
            }
        } else {
            nnVar.i(document, false);
            this.b = null;
        }
        nnVar.m(false, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        krd krdVar = this.d;
        super.dispatchDraw(canvas);
        f();
        nn nnVar = this.c;
        nnVar.k(Integer.valueOf(this.f));
        eod eodVar = this.b;
        if (eodVar != null) {
            canvas2 = canvas;
            eodVar.c((getMeasuredWidth() - this.b.j()) - an.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, ord.u0(ord.k6, krdVar), canvas2);
        } else {
            canvas2 = canvas;
            nnVar.draw(canvas2);
        }
        if (this.e) {
            Paint c = krdVar != null ? krdVar.c("paintDivider") : ord.h0;
            if (c != null) {
                canvas2.drawLine(qo6.a0 ? 0.0f : an.M(23.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qo6.a0 ? an.M(23.0f) : 0), getMeasuredHeight() - 1, c);
            }
        }
    }

    public final void e(int i) {
        i5b i5bVar = this.a;
        if (i <= 0) {
            i5bVar.i(null);
            return;
        }
        i5bVar.i(new ud(i, this.d, getContext(), false));
        i5bVar.setDrawablePadding(an.M(6.0f));
    }

    public final void f() {
        nn nnVar = this.c;
        nnVar.setBounds((getWidth() - nnVar.s) - an.M(21.0f), (getHeight() - nnVar.s) / 2, getWidth() - an.M(21.0f), (getHeight() + nnVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), TLObject.FLAG_30));
    }

    @Override // hrd
    public final void updateColors() {
        i5b i5bVar = this.a;
        if (i5bVar != null) {
            i5bVar.setTextColor(ord.u0(ord.A6, this.d));
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
