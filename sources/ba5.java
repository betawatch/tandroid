// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ba5 extends nh8 {
    public final /* synthetic */ lb5 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba5(lb5 lb5Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(viewGroup, viewGroup2);
        this.T = lb5Var;
    }

    @Override // nh8
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        lb5 lb5Var = this.T;
        j95 j95Var = lb5Var.l1;
        l95 l95Var = lb5Var.s4;
        if (f > 0.0f) {
            float x = lb5Var.b.getX() + l95Var.getX();
            float y = lb5Var.b.getY() + l95Var.getY();
            RectF rectF = hl.P;
            rectF.set(x, y, j95Var.getMeasuredWidth() + x, j95Var.getMeasuredHeight() + y);
            canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
            canvas.translate(x, y);
            l95Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // nh8
    public final void f() {
        j95 j95Var = this.T.l1;
        super.f();
        for (int i = 0; i < j95Var.getChildCount(); i++) {
            j95Var.getChildAt(i).invalidate();
        }
    }
}
