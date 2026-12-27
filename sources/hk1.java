// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hk1 extends FrameLayout implements ypd {
    public j4b a;
    public vmd b;
    public nn c;
    public bqd d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = fqd.u0(fqd.l8[i2], this.d);
        } else {
            wp7 w1 = wp7.w1(i);
            np7 np7Var = z ? w1.K3 : w1.L3;
            b(np7Var != null ? np7Var.d(i2) : null);
        }
        invalidate();
    }

    public final void b(mp7 mp7Var) {
        bqd bqdVar = this.d;
        if (mp7Var != null) {
            this.f = mp7Var.e(0, bqdVar);
            return;
        }
        int i = fqd.m8;
        if (an.B(fqd.u0(i, bqdVar)) > 0.8f) {
            this.f = fqd.u0(fqd.h6, bqdVar);
        } else if (an.B(fqd.u0(i, bqdVar)) < 0.2f) {
            this.f = fqd.q1(0.5f, fqd.u0(fqd.u8, bqdVar));
        } else {
            this.f = fqd.s(fqd.u0(fqd.X5, bqdVar), fqd.q1(0.7f, xj8.H0(fqd.u0(i, bqdVar))));
        }
    }

    public final void c(long j, boolean z, boolean z2) {
        nn nnVar = this.c;
        if (j == 0) {
            nnVar.g(null, z2);
            if (this.b == null) {
                this.b = new vmd(oo6.M0(2131752236, null), 16.0f, null);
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
                this.b = new vmd(oo6.M0(2131752236, null), 16.0f, null);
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
        bqd bqdVar = this.d;
        super.dispatchDraw(canvas);
        f();
        nn nnVar = this.c;
        nnVar.k(Integer.valueOf(this.f));
        vmd vmdVar = this.b;
        if (vmdVar != null) {
            canvas2 = canvas;
            vmdVar.c((getMeasuredWidth() - this.b.j()) - an.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, fqd.u0(fqd.k6, bqdVar), canvas2);
        } else {
            canvas2 = canvas;
            nnVar.draw(canvas2);
        }
        if (this.e) {
            Paint c = bqdVar != null ? bqdVar.c("paintDivider") : fqd.h0;
            if (c != null) {
                canvas2.drawLine(oo6.a0 ? 0.0f : an.M(23.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (oo6.a0 ? an.M(23.0f) : 0), getMeasuredHeight() - 1, c);
            }
        }
    }

    public final void e(int i) {
        j4b j4bVar = this.a;
        if (i <= 0) {
            j4bVar.i(null);
            return;
        }
        j4bVar.i(new ud(i, this.d, getContext(), false));
        j4bVar.setDrawablePadding(an.M(6.0f));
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

    @Override // ypd
    public final void updateColors() {
        j4b j4bVar = this.a;
        if (j4bVar != null) {
            j4bVar.setTextColor(fqd.u0(fqd.A6, this.d));
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
