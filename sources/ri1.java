// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ri1 extends FrameLayout implements kvb {
    public tta a;
    public hsb b;
    public hm c;
    public nvb d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = svb.w0(svb.r8[i2], this.d);
        } else {
            qh7 s1 = qh7.s1(i);
            hh7 hh7Var = z ? s1.H3 : s1.I3;
            b(hh7Var != null ? hh7Var.d(i2) : null);
        }
        invalidate();
    }

    public final void b(gh7 gh7Var) {
        nvb nvbVar = this.d;
        if (gh7Var != null) {
            this.f = gh7Var.e(0, nvbVar);
            return;
        }
        int i = svb.s8;
        if (ul.B(svb.w0(i, nvbVar)) > 0.8f) {
            this.f = svb.w0(svb.n6, nvbVar);
        } else if (ul.B(svb.w0(i, nvbVar)) < 0.2f) {
            this.f = svb.r1(0.5f, svb.w0(svb.A8, nvbVar));
        } else {
            this.f = svb.v(svb.w0(svb.d6, nvbVar), svb.r1(0.7f, wa8.z0(svb.w0(i, nvbVar))));
        }
    }

    public final void c(long j, boolean z, boolean z2) {
        hm hmVar = this.c;
        if (j == 0) {
            hmVar.g(null, z2);
            if (this.b == null) {
                this.b = new hsb(fg6.M0(2131752270, null), 16.0f, null);
            }
        } else {
            hmVar.j(j, z2);
            this.b = null;
        }
        hmVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        hm hmVar = this.c;
        if (document == null) {
            hmVar.g(null, false);
            if (this.b == null) {
                this.b = new hsb(fg6.M0(2131752270, null), 16.0f, null);
            }
        } else {
            hmVar.i(document, false);
            this.b = null;
        }
        hmVar.m(false, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        nvb nvbVar = this.d;
        super.dispatchDraw(canvas);
        f();
        hm hmVar = this.c;
        hmVar.k(Integer.valueOf(this.f));
        hsb hsbVar = this.b;
        if (hsbVar != null) {
            canvas2 = canvas;
            hsbVar.c((getMeasuredWidth() - this.b.j()) - ul.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, svb.w0(svb.q6, nvbVar), canvas2);
        } else {
            canvas2 = canvas;
            hmVar.draw(canvas2);
        }
        if (this.e) {
            Paint e = nvbVar != null ? nvbVar.e("paintDivider") : svb.j0;
            if (e != null) {
                canvas2.drawLine(fg6.a0 ? 0.0f : ul.M(23.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fg6.a0 ? ul.M(23.0f) : 0), getMeasuredHeight() - 1, e);
            }
        }
    }

    public final void e(int i) {
        tta ttaVar = this.a;
        if (i <= 0) {
            ttaVar.i(null);
            return;
        }
        ttaVar.i(new rc(i, this.d, getContext(), false));
        ttaVar.setDrawablePadding(ul.M(6.0f));
    }

    public final void f() {
        hm hmVar = this.c;
        hmVar.setBounds((getWidth() - hmVar.s) - ul.M(21.0f), (getHeight() - hmVar.s) / 2, getWidth() - ul.M(21.0f), (getHeight() + hmVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(50.0f), TLObject.FLAG_30));
    }

    @Override // kvb
    public final void updateColors() {
        tta ttaVar = this.a;
        if (ttaVar != null) {
            ttaVar.setTextColor(svb.w0(svb.G6, this.d));
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
