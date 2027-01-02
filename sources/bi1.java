// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bi1 extends FrameLayout implements xue {
    public nka a;
    public tre b;
    public cn c;
    public ave d;
    public boolean e;
    public int f;

    public final void a(int i, int i2, boolean z) {
        if (i2 < 0) {
            b(null);
        } else if (i2 < 7) {
            this.f = eve.u0(eve.l8[i2], this.d);
        } else {
            rd7 w1 = rd7.w1(i);
            vz0 vz0Var = z ? w1.K3 : w1.L3;
            b(vz0Var != null ? vz0Var.g(i2) : null);
        }
        invalidate();
    }

    public final void b(hd7 hd7Var) {
        ave aveVar = this.d;
        if (hd7Var != null) {
            this.f = hd7Var.e(0, aveVar);
            return;
        }
        int i = eve.m8;
        if (pm.B(eve.u0(i, aveVar)) > 0.8f) {
            this.f = eve.u0(eve.h6, aveVar);
        } else if (pm.B(eve.u0(i, aveVar)) < 0.2f) {
            this.f = eve.q1(0.5f, eve.u0(eve.u8, aveVar));
        } else {
            this.f = eve.s(eve.u0(eve.X5, aveVar), eve.q1(0.7f, d78.H0(eve.u0(i, aveVar))));
        }
    }

    public final void c(long j, boolean z, boolean z2) {
        cn cnVar = this.c;
        if (j == 0) {
            cnVar.i(null, z2);
            if (this.b == null) {
                this.b = new tre(md6.M0(2131752236, null), 16.0f, null);
            }
        } else {
            cnVar.j(j, z2);
            this.b = null;
        }
        cnVar.m(z, z2);
    }

    public final void d(dsb dsbVar) {
        cn cnVar = this.c;
        if (dsbVar == null) {
            cnVar.i(null, false);
            if (this.b == null) {
                this.b = new tre(md6.M0(2131752236, null), 16.0f, null);
            }
        } else {
            cnVar.h(dsbVar, false);
            this.b = null;
        }
        cnVar.m(false, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        ave aveVar = this.d;
        super.dispatchDraw(canvas);
        f();
        cn cnVar = this.c;
        cnVar.k(Integer.valueOf(this.f));
        tre treVar = this.b;
        if (treVar != null) {
            canvas2 = canvas;
            treVar.c((getMeasuredWidth() - this.b.j()) - pm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, eve.u0(eve.k6, aveVar), canvas2);
        } else {
            canvas2 = canvas;
            cnVar.draw(canvas2);
        }
        if (this.e) {
            Paint c = aveVar != null ? aveVar.c("paintDivider") : eve.h0;
            if (c != null) {
                canvas2.drawLine(md6.a0 ? 0.0f : pm.M(23.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (md6.a0 ? pm.M(23.0f) : 0), getMeasuredHeight() - 1, c);
            }
        }
    }

    public final void e(int i) {
        nka nkaVar = this.a;
        if (i <= 0) {
            nkaVar.i(null);
            return;
        }
        nkaVar.i(new sd(i, this.d, getContext(), false));
        nkaVar.setDrawablePadding(pm.M(6.0f));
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

    @Override // xue
    public final void updateColors() {
        nka nkaVar = this.a;
        if (nkaVar != null) {
            nkaVar.setTextColor(eve.u0(eve.A6, this.d));
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
