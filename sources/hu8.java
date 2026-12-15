// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hu8 extends xu8 {
    public final /* synthetic */ iu8 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu8(iu8 iu8Var, Context context) {
        super(context);
        this.O = iu8Var;
    }

    @Override // xu8, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ju8 ju8Var = this.O.d;
        if (this.r.getVisibility() == 0) {
            RectF rectF = bm.P;
            rectF.set(r1.getLeft(), r1.getTop(), r1.getRight(), r1.getBottom());
            ju8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, ju8Var.n.P);
            canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), ju8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}
