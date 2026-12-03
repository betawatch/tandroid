// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ub5 extends ij8 {
    public final /* synthetic */ fd5 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub5(fd5 fd5Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(viewGroup, viewGroup2);
        this.T = fd5Var;
    }

    @Override // ij8
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        fd5 fd5Var = this.T;
        cb5 cb5Var = fd5Var.h1;
        eb5 eb5Var = fd5Var.o4;
        if (f > 0.0f) {
            float x = fd5Var.b.getX() + eb5Var.getX();
            float y = fd5Var.b.getY() + eb5Var.getY();
            RectF rectF = pl.P;
            rectF.set(x, y, cb5Var.getMeasuredWidth() + x, cb5Var.getMeasuredHeight() + y);
            canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
            canvas.translate(x, y);
            eb5Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // ij8
    public final void f() {
        cb5 cb5Var = this.T.h1;
        super.f();
        for (int i = 0; i < cb5Var.getChildCount(); i++) {
            cb5Var.getChildAt(i).invalidate();
        }
    }
}
