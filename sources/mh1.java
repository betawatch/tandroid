// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mh1 extends FrameLayout implements qrb {
    public xpa a;
    public mob b;
    public ul c;
    public trb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = xrb.v0(xrb.r8[i2], this.d);
        } else {
            ef7 s1 = ef7.s1(i);
            ve7 ve7Var = z ? s1.F3 : s1.G3;
            b(ve7Var != null ? ve7Var.d(i2) : null);
        }
        invalidate();
    }

    public final void b(ue7 ue7Var) {
        trb trbVar = this.d;
        if (ue7Var != null) {
            this.f = ue7Var.e(0, trbVar);
            return;
        }
        int i = xrb.s8;
        if (hl.B(xrb.v0(i, trbVar)) > 0.8f) {
            this.f = xrb.v0(xrb.n6, trbVar);
        } else if (hl.B(xrb.v0(i, trbVar)) < 0.2f) {
            this.f = xrb.p1(0.5f, xrb.v0(xrb.A8, trbVar));
        } else {
            this.f = xrb.v(xrb.v0(xrb.d6, trbVar), xrb.p1(0.7f, n78.y0(xrb.v0(i, trbVar))));
        }
    }

    public final void c(long j, boolean z, boolean z2) {
        ul ulVar = this.c;
        if (j == 0) {
            ulVar.g(null, z2);
            if (this.b == null) {
                this.b = new mob(xd6.M0(2131752269, null), 16.0f, null);
            }
        } else {
            ulVar.j(j, z2);
            this.b = null;
        }
        ulVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        ul ulVar = this.c;
        if (document == null) {
            ulVar.g(null, false);
            if (this.b == null) {
                this.b = new mob(xd6.M0(2131752269, null), 16.0f, null);
            }
        } else {
            ulVar.i(document, false);
            this.b = null;
        }
        ulVar.m(false, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        trb trbVar = this.d;
        super.dispatchDraw(canvas);
        f();
        ul ulVar = this.c;
        ulVar.k(Integer.valueOf(this.f));
        mob mobVar = this.b;
        if (mobVar != null) {
            canvas2 = canvas;
            mobVar.c((getMeasuredWidth() - this.b.j()) - hl.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, xrb.v0(xrb.q6, trbVar), canvas2);
        } else {
            canvas2 = canvas;
            ulVar.draw(canvas2);
        }
        if (this.e) {
            Paint d = trbVar != null ? trbVar.d("paintDivider") : xrb.j0;
            if (d != null) {
                canvas2.drawLine(xd6.a0 ? 0.0f : hl.M(23.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xd6.a0 ? hl.M(23.0f) : 0), getMeasuredHeight() - 1, d);
            }
        }
    }

    public final void e(int i) {
        xpa xpaVar = this.a;
        if (i <= 0) {
            xpaVar.i(null);
            return;
        }
        xpaVar.i(new hc(i, this.d, getContext(), false));
        xpaVar.setDrawablePadding(hl.M(6.0f));
    }

    public final void f() {
        ul ulVar = this.c;
        ulVar.setBounds((getWidth() - ulVar.s) - hl.M(21.0f), (getHeight() - ulVar.s) / 2, getWidth() - hl.M(21.0f), (getHeight() + ulVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(50.0f), TLObject.FLAG_30));
    }

    @Override // qrb
    public final void updateColors() {
        xpa xpaVar = this.a;
        if (xpaVar != null) {
            xpaVar.setTextColor(xrb.v0(xrb.G6, this.d));
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
