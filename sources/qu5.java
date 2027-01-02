// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qu5 extends cjf {
    public float f;
    public float h;
    public final Paint n;
    public float r;
    public mlf s;
    public final /* synthetic */ xu5 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu5(xu5 xu5Var, Context context) {
        super(xu5Var, context);
        this.w = xu5Var;
        this.n = new Paint();
    }

    @Override // cjf, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        xu5 xu5Var = this.w;
        xu5Var.O1.setTranslationY(pm.M(64.0f) + pm.M(6.0f) + (xu5Var.w1 - xu5Var.u0));
        float f = xu5Var.h2 + xu5Var.n2;
        r0b r0bVar = xu5Var.s1;
        if (r0bVar.getVisibility() != 0) {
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
        r0bVar.setTranslationY(xu5Var.w1 + this.f);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        xu5 xu5Var = this.w;
        if (view != xu5Var.O1) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, view.getY() - pm.M(4.0f), getMeasuredWidth(), view.getY() + xu5Var.d2 + 1.0f);
        canvas.drawColor(im2.p(eve.v0(null, eve.X5, false), (int) (xu5Var.a2 * 255.0f)));
        int p = im2.p(eve.v0(null, eve.X6, false), (int) (xu5Var.a2 * 255.0f));
        Paint paint = this.n;
        paint.setColor(p);
        canvas.drawRect(0.0f, view.getY() + xu5Var.d2, getMeasuredWidth(), view.getY() + xu5Var.d2 + 1.0f, paint);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        mlf mlfVar = this.s;
        if (mlfVar != null) {
            ((llf) mlfVar.b).b = true;
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        if (view == this.w.m2 && this.s == null) {
            this.s = new mlf(view);
        }
    }
}
