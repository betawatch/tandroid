// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rt8 extends hu8 {
    public final /* synthetic */ st8 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rt8(st8 st8Var, Context context) {
        super(context);
        this.O = st8Var;
    }

    @Override // hu8, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        tt8 tt8Var = this.O.d;
        if (this.r.getVisibility() == 0) {
            RectF rectF = bm.P;
            rectF.set(r1.getLeft(), r1.getTop(), r1.getRight(), r1.getBottom());
            tt8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, tt8Var.n.P);
            canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), tt8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}
