// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class nd5 extends ul8 {
    public final /* synthetic */ xe5 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nd5(xe5 xe5Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(viewGroup, viewGroup2);
        this.T = xe5Var;
    }

    @Override // ul8
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        xe5 xe5Var = this.T;
        vc5 vc5Var = xe5Var.h1;
        xc5 xc5Var = xe5Var.o4;
        if (f > 0.0f) {
            float x = xe5Var.b.getX() + xc5Var.getX();
            float y = xe5Var.b.getY() + xc5Var.getY();
            RectF rectF = am.P;
            rectF.set(x, y, vc5Var.getMeasuredWidth() + x, vc5Var.getMeasuredHeight() + y);
            canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
            canvas.translate(x, y);
            xc5Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // ul8
    public final void f() {
        vc5 vc5Var = this.T.h1;
        super.f();
        for (int i = 0; i < vc5Var.getChildCount(); i++) {
            vc5Var.getChildAt(i).invalidate();
        }
    }
}
