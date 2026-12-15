// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ku8 extends av8 {
    public final /* synthetic */ lu8 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku8(lu8 lu8Var, Context context) {
        super(context);
        this.O = lu8Var;
    }

    @Override // av8, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        mu8 mu8Var = this.O.d;
        if (this.r.getVisibility() == 0) {
            RectF rectF = bm.P;
            rectF.set(r1.getLeft(), r1.getTop(), r1.getRight(), r1.getBottom());
            mu8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, mu8Var.n.P);
            canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), mu8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}
