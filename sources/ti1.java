// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ti1 extends FrameLayout implements h0c {
    public xxa a;
    public dxb b;
    public om c;
    public k0c d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = p0c.u0(p0c.l8[i2], this.d);
        } else {
            pk7 u1 = pk7.u1(i);
            gk7 gk7Var = z ? u1.H3 : u1.I3;
            b(gk7Var != null ? gk7Var.d(i2) : null);
        }
        invalidate();
    }

    public final void b(fk7 fk7Var) {
        k0c k0cVar = this.d;
        if (fk7Var != null) {
            this.f = fk7Var.e(0, k0cVar);
            return;
        }
        int i = p0c.m8;
        if (bm.B(p0c.u0(i, k0cVar)) > 0.8f) {
            this.f = p0c.u0(p0c.h6, k0cVar);
        } else if (bm.B(p0c.u0(i, k0cVar)) < 0.2f) {
            this.f = p0c.p1(0.5f, p0c.u0(p0c.u8, k0cVar));
        } else {
            this.f = p0c.s(p0c.u0(p0c.X5, k0cVar), p0c.p1(0.7f, oe8.A0(p0c.u0(i, k0cVar))));
        }
    }

    public final void c(long j, boolean z, boolean z2) {
        om omVar = this.c;
        if (j == 0) {
            omVar.g(null, z2);
            if (this.b == null) {
                this.b = new dxb(wi6.M0(2131752268, null), 16.0f, null);
            }
        } else {
            omVar.j(j, z2);
            this.b = null;
        }
        omVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        om omVar = this.c;
        if (document == null) {
            omVar.g(null, false);
            if (this.b == null) {
                this.b = new dxb(wi6.M0(2131752268, null), 16.0f, null);
            }
        } else {
            omVar.i(document, false);
            this.b = null;
        }
        omVar.m(false, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        k0c k0cVar = this.d;
        super.dispatchDraw(canvas);
        f();
        om omVar = this.c;
        omVar.k(Integer.valueOf(this.f));
        dxb dxbVar = this.b;
        if (dxbVar != null) {
            canvas2 = canvas;
            dxbVar.c((getMeasuredWidth() - this.b.j()) - bm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, p0c.u0(p0c.k6, k0cVar), canvas2);
        } else {
            canvas2 = canvas;
            omVar.draw(canvas2);
        }
        if (this.e) {
            Paint c = k0cVar != null ? k0cVar.c("paintDivider") : p0c.h0;
            if (c != null) {
                canvas2.drawLine(wi6.a0 ? 0.0f : bm.M(23.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (wi6.a0 ? bm.M(23.0f) : 0), getMeasuredHeight() - 1, c);
            }
        }
    }

    public final void e(int i) {
        xxa xxaVar = this.a;
        if (i <= 0) {
            xxaVar.i(null);
            return;
        }
        xxaVar.i(new sc(i, this.d, getContext(), false));
        xxaVar.setDrawablePadding(bm.M(6.0f));
    }

    public final void f() {
        om omVar = this.c;
        omVar.setBounds((getWidth() - omVar.s) - bm.M(21.0f), (getHeight() - omVar.s) / 2, getWidth() - bm.M(21.0f), (getHeight() + omVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
    }

    @Override // h0c
    public final void updateColors() {
        xxa xxaVar = this.a;
        if (xxaVar != null) {
            xxaVar.setTextColor(p0c.u0(p0c.A6, this.d));
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
