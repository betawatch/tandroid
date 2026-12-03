// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class sb5 extends hj8 {
    public final /* synthetic */ dd5 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb5(dd5 dd5Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(viewGroup, viewGroup2);
        this.T = dd5Var;
    }

    @Override // hj8
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        dd5 dd5Var = this.T;
        ab5 ab5Var = dd5Var.h1;
        cb5 cb5Var = dd5Var.o4;
        if (f > 0.0f) {
            float x = dd5Var.b.getX() + cb5Var.getX();
            float y = dd5Var.b.getY() + cb5Var.getY();
            RectF rectF = ol.P;
            rectF.set(x, y, ab5Var.getMeasuredWidth() + x, ab5Var.getMeasuredHeight() + y);
            canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
            canvas.translate(x, y);
            cb5Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // hj8
    public final void f() {
        ab5 ab5Var = this.T.h1;
        super.f();
        for (int i = 0; i < ab5Var.getChildCount(); i++) {
            ab5Var.getChildAt(i).invalidate();
        }
    }
}
