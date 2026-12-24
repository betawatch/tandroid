// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ok1 extends FrameLayout implements e8c {
    public p5b a;
    public z4c b;
    public pn c;
    public h8c d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = l8c.u0(l8c.l8[i2], this.d);
        } else {
            pq7 v1 = pq7.v1(i);
            gq7 gq7Var = z ? v1.K3 : v1.L3;
            b(gq7Var != null ? gq7Var.d(i2) : null);
        }
        invalidate();
    }

    public final void b(fq7 fq7Var) {
        h8c h8cVar = this.d;
        if (fq7Var != null) {
            this.f = fq7Var.e(0, h8cVar);
            return;
        }
        int i = l8c.m8;
        if (cn.B(l8c.u0(i, h8cVar)) > 0.8f) {
            this.f = l8c.u0(l8c.h6, h8cVar);
        } else if (cn.B(l8c.u0(i, h8cVar)) < 0.2f) {
            this.f = l8c.q1(0.5f, l8c.u0(l8c.u8, h8cVar));
        } else {
            this.f = l8c.s(l8c.u0(l8c.X5, h8cVar), l8c.q1(0.7f, dl8.H0(l8c.u0(i, h8cVar))));
        }
    }

    public final void c(long j, boolean z, boolean z2) {
        pn pnVar = this.c;
        if (j == 0) {
            pnVar.g(null, z2);
            if (this.b == null) {
                this.b = new z4c(xo6.M0(2131752236, null), 16.0f, null);
            }
        } else {
            pnVar.j(j, z2);
            this.b = null;
        }
        pnVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        pn pnVar = this.c;
        if (document == null) {
            pnVar.g(null, false);
            if (this.b == null) {
                this.b = new z4c(xo6.M0(2131752236, null), 16.0f, null);
            }
        } else {
            pnVar.i(document, false);
            this.b = null;
        }
        pnVar.m(false, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        h8c h8cVar = this.d;
        super.dispatchDraw(canvas);
        f();
        pn pnVar = this.c;
        pnVar.k(Integer.valueOf(this.f));
        z4c z4cVar = this.b;
        if (z4cVar != null) {
            canvas2 = canvas;
            z4cVar.c((getMeasuredWidth() - this.b.j()) - cn.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, l8c.u0(l8c.k6, h8cVar), canvas2);
        } else {
            canvas2 = canvas;
            pnVar.draw(canvas2);
        }
        if (this.e) {
            Paint c = h8cVar != null ? h8cVar.c("paintDivider") : l8c.h0;
            if (c != null) {
                canvas2.drawLine(xo6.a0 ? 0.0f : cn.M(23.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xo6.a0 ? cn.M(23.0f) : 0), getMeasuredHeight() - 1, c);
            }
        }
    }

    public final void e(int i) {
        p5b p5bVar = this.a;
        if (i <= 0) {
            p5bVar.i(null);
            return;
        }
        p5bVar.i(new ud(i, this.d, getContext(), false));
        p5bVar.setDrawablePadding(cn.M(6.0f));
    }

    public final void f() {
        pn pnVar = this.c;
        pnVar.setBounds((getWidth() - pnVar.s) - cn.M(21.0f), (getHeight() - pnVar.s) / 2, getWidth() - cn.M(21.0f), (getHeight() + pnVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), TLObject.FLAG_30));
    }

    @Override // e8c
    public final void updateColors() {
        p5b p5bVar = this.a;
        if (p5bVar != null) {
            p5bVar.setTextColor(l8c.u0(l8c.A6, this.d));
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
