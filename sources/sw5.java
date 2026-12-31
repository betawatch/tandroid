// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sw5 extends djf {
    public float f;
    public float h;
    public final Paint n;
    public float r;
    public c27 s;
    public final /* synthetic */ zw5 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sw5(zw5 zw5Var, Context context) {
        super(zw5Var, context);
        this.w = zw5Var;
        this.n = new Paint();
    }

    @Override // djf, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        zw5 zw5Var = this.w;
        zw5Var.O1.setTranslationY(pm.M(64.0f) + pm.M(6.0f) + (zw5Var.w1 - zw5Var.u0));
        float f = zw5Var.h2 + zw5Var.n2;
        r5b r5bVar = zw5Var.s1;
        if (r5bVar.getVisibility() != 0) {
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
        r5bVar.setTranslationY(zw5Var.w1 + this.f);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        zw5 zw5Var = this.w;
        if (view != zw5Var.O1) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, view.getY() - pm.M(4.0f), getMeasuredWidth(), view.getY() + zw5Var.d2 + 1.0f);
        canvas.drawColor(en2.p(ave.v0(null, ave.X5, false), (int) (zw5Var.a2 * 255.0f)));
        int p = en2.p(ave.v0(null, ave.X6, false), (int) (zw5Var.a2 * 255.0f));
        Paint paint = this.n;
        paint.setColor(p);
        canvas.drawRect(0.0f, view.getY() + zw5Var.d2, getMeasuredWidth(), view.getY() + zw5Var.d2 + 1.0f, paint);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c27 c27Var = this.s;
        if (c27Var != null) {
            ((mlf) c27Var.b).b = true;
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        if (view == this.w.m2 && this.s == null) {
            this.s = new c27(view);
        }
    }
}
