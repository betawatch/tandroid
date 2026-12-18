// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qj1 extends FrameLayout implements c6c {
    public t3b a;
    public y2c b;
    public pm c;
    public f6c d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = j6c.u0(j6c.l8[i2], this.d);
        } else {
            ep7 s1 = ep7.s1(i);
            vo7 vo7Var = z ? s1.K3 : s1.L3;
            b(vo7Var != null ? vo7Var.d(i2) : null);
        }
        invalidate();
    }

    public final void b(uo7 uo7Var) {
        f6c f6cVar = this.d;
        if (uo7Var != null) {
            this.f = uo7Var.e(0, f6cVar);
            return;
        }
        int i = j6c.m8;
        if (cm.B(j6c.u0(i, f6cVar)) > 0.8f) {
            this.f = j6c.u0(j6c.h6, f6cVar);
        } else if (cm.B(j6c.u0(i, f6cVar)) < 0.2f) {
            this.f = j6c.p1(0.5f, j6c.u0(j6c.u8, f6cVar));
        } else {
            this.f = j6c.s(j6c.u0(j6c.X5, f6cVar), j6c.p1(0.7f, qj8.H0(j6c.u0(i, f6cVar))));
        }
    }

    public final void c(long j, boolean z, boolean z2) {
        pm pmVar = this.c;
        if (j == 0) {
            pmVar.g(null, z2);
            if (this.b == null) {
                this.b = new y2c(on6.M0(2131752271, null), 16.0f, null);
            }
        } else {
            pmVar.j(j, z2);
            this.b = null;
        }
        pmVar.m(z, z2);
    }

    public final void d(TLRPC.Document document) {
        pm pmVar = this.c;
        if (document == null) {
            pmVar.g(null, false);
            if (this.b == null) {
                this.b = new y2c(on6.M0(2131752271, null), 16.0f, null);
            }
        } else {
            pmVar.i(document, false);
            this.b = null;
        }
        pmVar.m(false, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        f6c f6cVar = this.d;
        super.dispatchDraw(canvas);
        f();
        pm pmVar = this.c;
        pmVar.k(Integer.valueOf(this.f));
        y2c y2cVar = this.b;
        if (y2cVar != null) {
            canvas2 = canvas;
            y2cVar.c((getMeasuredWidth() - this.b.j()) - cm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, j6c.u0(j6c.k6, f6cVar), canvas2);
        } else {
            canvas2 = canvas;
            pmVar.draw(canvas2);
        }
        if (this.e) {
            Paint c = f6cVar != null ? f6cVar.c("paintDivider") : j6c.h0;
            if (c != null) {
                canvas2.drawLine(on6.a0 ? 0.0f : cm.M(23.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (on6.a0 ? cm.M(23.0f) : 0), getMeasuredHeight() - 1, c);
            }
        }
    }

    public final void e(int i) {
        t3b t3bVar = this.a;
        if (i <= 0) {
            t3bVar.i(null);
            return;
        }
        t3bVar.i(new sc(i, this.d, getContext(), false));
        t3bVar.setDrawablePadding(cm.M(6.0f));
    }

    public final void f() {
        pm pmVar = this.c;
        pmVar.setBounds((getWidth() - pmVar.s) - cm.M(21.0f), (getHeight() - pmVar.s) / 2, getWidth() - cm.M(21.0f), (getHeight() + pmVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(50.0f), TLObject.FLAG_30));
    }

    @Override // c6c
    public final void updateColors() {
        t3b t3bVar = this.a;
        if (t3bVar != null) {
            t3bVar.setTextColor(j6c.u0(j6c.A6, this.d));
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
