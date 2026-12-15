// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lu8 extends bv8 {
    public final /* synthetic */ mu8 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu8(mu8 mu8Var, Context context) {
        super(context);
        this.O = mu8Var;
    }

    @Override // bv8, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        nu8 nu8Var = this.O.d;
        if (this.r.getVisibility() == 0) {
            RectF rectF = bm.P;
            rectF.set(r1.getLeft(), r1.getTop(), r1.getRight(), r1.getBottom());
            nu8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, nu8Var.n.P);
            canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), nu8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}
