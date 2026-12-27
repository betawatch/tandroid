// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class s56 extends jfe {
    public float f;
    public float h;
    public final Paint n;
    public float r;
    public sg8 s;
    public final /* synthetic */ a66 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s56(a66 a66Var, Context context) {
        super(a66Var, context);
        this.w = a66Var;
        this.n = new Paint();
    }

    @Override // jfe, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a66 a66Var = this.w;
        a66Var.O1.setTranslationY(an.M(64.0f) + an.M(6.0f) + (a66Var.w1 - a66Var.u0));
        float f = a66Var.h2 + a66Var.n2;
        ilb ilbVar = a66Var.s1;
        if (ilbVar.getVisibility() != 0) {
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
        ilbVar.setTranslationY(a66Var.w1 + this.f);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a66 a66Var = this.w;
        if (view != a66Var.O1) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, view.getY() - an.M(4.0f), getMeasuredWidth(), view.getY() + a66Var.d2 + 1.0f);
        canvas.drawColor(fr2.p(fqd.v0(null, fqd.X5, false), (int) (a66Var.a2 * 255.0f)));
        int p = fr2.p(fqd.v0(null, fqd.X6, false), (int) (a66Var.a2 * 255.0f));
        Paint paint = this.n;
        paint.setColor(p);
        canvas.drawRect(0.0f, view.getY() + a66Var.d2, getMeasuredWidth(), view.getY() + a66Var.d2 + 1.0f, paint);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        sg8 sg8Var = this.s;
        if (sg8Var != null) {
            ((qhe) sg8Var.b).b = true;
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        if (view == this.w.m2 && this.s == null) {
            this.s = new sg8(view);
        }
    }
}
