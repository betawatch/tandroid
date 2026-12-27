// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ck5 extends yt8 {
    public final /* synthetic */ nl5 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck5(nl5 nl5Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(viewGroup, viewGroup2);
        this.T = nl5Var;
    }

    @Override // yt8
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        nl5 nl5Var = this.T;
        kj5 kj5Var = nl5Var.k1;
        mj5 mj5Var = nl5Var.r4;
        if (f > 0.0f) {
            float x = nl5Var.b.getX() + mj5Var.getX();
            float y = nl5Var.b.getY() + mj5Var.getY();
            RectF rectF = an.P;
            rectF.set(x, y, kj5Var.getMeasuredWidth() + x, kj5Var.getMeasuredHeight() + y);
            canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
            canvas.translate(x, y);
            mj5Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // yt8
    public final void f() {
        kj5 kj5Var = this.T.k1;
        super.f();
        for (int i = 0; i < kj5Var.getChildCount(); i++) {
            kj5Var.getChildAt(i).invalidate();
        }
    }
}
