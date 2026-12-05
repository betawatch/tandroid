// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fs8 extends us8 {
    public final /* synthetic */ gs8 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fs8(gs8 gs8Var, Context context) {
        super(context);
        this.O = gs8Var;
    }

    @Override // us8, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        hs8 hs8Var = this.O.d;
        if (this.r.getVisibility() == 0) {
            RectF rectF = pl.P;
            rectF.set(r1.getLeft(), r1.getTop(), r1.getRight(), r1.getBottom());
            hs8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, hs8Var.n.P);
            canvas.drawRoundRect(rectF, pl.M(6.0f), pl.M(6.0f), hs8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}
