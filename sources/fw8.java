// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class fw8 extends uw8 {
    public final /* synthetic */ gw8 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fw8(gw8 gw8Var, Context context) {
        super(context);
        this.O = gw8Var;
    }

    @Override // uw8, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        hw8 hw8Var = this.O.d;
        if (this.r.getVisibility() == 0) {
            RectF rectF = bm.P;
            rectF.set(r1.getLeft(), r1.getTop(), r1.getRight(), r1.getBottom());
            hw8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, hw8Var.n.P);
            canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), hw8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}
