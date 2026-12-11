// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class py5 extends bkc {
    public float f;
    public float h;
    public final Paint n;
    public float r;
    public op9 s;
    public final /* synthetic */ yy5 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public py5(yy5 yy5Var, Context context) {
        super(yy5Var, context);
        this.w = yy5Var;
        this.n = new Paint();
    }

    @Override // bkc, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        yy5 yy5Var = this.w;
        yy5Var.L1.setTranslationY(am.M(64.0f) + am.M(6.0f) + (yy5Var.t1 - yy5Var.r0));
        float f = yy5Var.e2 + yy5Var.k2;
        gbb gbbVar = yy5Var.p1;
        if (gbbVar.getVisibility() != 0) {
            this.f = f;
            this.h = f;
        } else {
            float f2 = this.h;
            if (f2 != f) {
                this.h = f;
                this.r = (f - this.f) * 0.10666667f;
            } else {
                f = f2;
            }
        }
        float f3 = this.f;
        if (f3 != f) {
            float f4 = this.r;
            float f5 = f3 + f4;
            this.f = f5;
            if (f4 > 0.0f && f5 > f) {
                this.f = f;
            } else if (f4 >= 0.0f || f5 >= f) {
                invalidate();
            } else {
                this.f = f;
            }
        }
        gbbVar.setTranslationY(yy5Var.t1 + this.f);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yy5 yy5Var = this.w;
        if (view != yy5Var.L1) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, view.getY() - am.M(4.0f), getMeasuredWidth(), view.getY() + yy5Var.a2 + 1.0f);
        canvas.drawColor(vo2.o(jwb.x0(null, jwb.d6, false), (int) (yy5Var.X1 * 255.0f)));
        int o = vo2.o(jwb.x0(null, jwb.d7, false), (int) (yy5Var.X1 * 255.0f));
        Paint paint = this.n;
        paint.setColor(o);
        canvas.drawRect(0.0f, view.getY() + yy5Var.a2, getMeasuredWidth(), view.getY() + yy5Var.a2 + 1.0f, paint);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op9 op9Var = this.s;
        if (op9Var != null) {
            ((jmc) op9Var.b).b = true;
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        if (view == this.w.j2 && this.s == null) {
            this.s = new op9(view);
        }
    }
}
