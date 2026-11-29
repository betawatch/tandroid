// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class co8 extends ro8 {
    public final /* synthetic */ do8 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public co8(do8 do8Var, Context context) {
        super(context);
        this.O = do8Var;
    }

    @Override // ro8, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        eo8 eo8Var = this.O.d;
        if (this.r.getVisibility() == 0) {
            RectF rectF = hm.P;
            rectF.set(r1.getLeft(), r1.getTop(), r1.getRight(), r1.getBottom());
            eo8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, eo8Var.n.P);
            canvas.drawRoundRect(rectF, hm.L(6.0f), hm.L(6.0f), eo8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}
