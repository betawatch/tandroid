// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class oz5 extends dmc {
    public float f;
    public float h;
    public final Paint n;
    public float r;
    public cn9 s;
    public final /* synthetic */ xz5 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oz5(xz5 xz5Var, Context context) {
        super(xz5Var, context);
        this.w = xz5Var;
        this.n = new Paint();
    }

    @Override // dmc, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        xz5 xz5Var = this.w;
        xz5Var.L1.setTranslationY(bm.M(64.0f) + bm.M(6.0f) + (xz5Var.t1 - xz5Var.r0));
        float f = xz5Var.e2 + xz5Var.k2;
        xcb xcbVar = xz5Var.p1;
        if (xcbVar.getVisibility() != 0) {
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
        xcbVar.setTranslationY(xz5Var.t1 + this.f);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        xz5 xz5Var = this.w;
        if (view != xz5Var.L1) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, view.getY() - bm.M(4.0f), getMeasuredWidth(), view.getY() + xz5Var.a2 + 1.0f);
        canvas.drawColor(hp2.o(eyb.v0(null, eyb.X5, false), (int) (xz5Var.X1 * 255.0f)));
        int o = hp2.o(eyb.v0(null, eyb.X6, false), (int) (xz5Var.X1 * 255.0f));
        Paint paint = this.n;
        paint.setColor(o);
        canvas.drawRect(0.0f, view.getY() + xz5Var.a2, getMeasuredWidth(), view.getY() + xz5Var.a2 + 1.0f, paint);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cn9 cn9Var = this.s;
        if (cn9Var != null) {
            ((loc) cn9Var.b).b = true;
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        if (view == this.w.j2 && this.s == null) {
            this.s = new cn9(view);
        }
    }
}
