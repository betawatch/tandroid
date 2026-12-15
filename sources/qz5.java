// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qz5 extends gmc {
    public float f;
    public float h;
    public final Paint n;
    public float r;
    public en9 s;
    public final /* synthetic */ zz5 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qz5(zz5 zz5Var, Context context) {
        super(zz5Var, context);
        this.w = zz5Var;
        this.n = new Paint();
    }

    @Override // gmc, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        zz5 zz5Var = this.w;
        zz5Var.L1.setTranslationY(bm.M(64.0f) + bm.M(6.0f) + (zz5Var.t1 - zz5Var.r0));
        float f = zz5Var.e2 + zz5Var.k2;
        zcb zcbVar = zz5Var.p1;
        if (zcbVar.getVisibility() != 0) {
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
        zcbVar.setTranslationY(zz5Var.t1 + this.f);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        zz5 zz5Var = this.w;
        if (view != zz5Var.L1) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, view.getY() - bm.M(4.0f), getMeasuredWidth(), view.getY() + zz5Var.a2 + 1.0f);
        canvas.drawColor(hp2.o(gyb.v0(null, gyb.X5, false), (int) (zz5Var.X1 * 255.0f)));
        int o = hp2.o(gyb.v0(null, gyb.X6, false), (int) (zz5Var.X1 * 255.0f));
        Paint paint = this.n;
        paint.setColor(o);
        canvas.drawRect(0.0f, view.getY() + zz5Var.a2, getMeasuredWidth(), view.getY() + zz5Var.a2 + 1.0f, paint);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        en9 en9Var = this.s;
        if (en9Var != null) {
            ((ooc) en9Var.b).b = true;
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        if (view == this.w.j2 && this.s == null) {
            this.s = new en9(view);
        }
    }
}
