// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ht8 extends xt8 {
    public final /* synthetic */ it8 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ht8(it8 it8Var, Context context) {
        super(context);
        this.O = it8Var;
    }

    @Override // xt8, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        jt8 jt8Var = this.O.d;
        if (this.r.getVisibility() == 0) {
            RectF rectF = am.P;
            rectF.set(r1.getLeft(), r1.getTop(), r1.getRight(), r1.getBottom());
            jt8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, jt8Var.n.P);
            canvas.drawRoundRect(rectF, am.M(6.0f), am.M(6.0f), jt8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}
