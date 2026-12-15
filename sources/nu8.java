// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nu8 extends dv8 {
    public final /* synthetic */ ou8 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nu8(ou8 ou8Var, Context context) {
        super(context);
        this.O = ou8Var;
    }

    @Override // dv8, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        pu8 pu8Var = this.O.d;
        if (this.r.getVisibility() == 0) {
            RectF rectF = bm.P;
            rectF.set(r1.getLeft(), r1.getTop(), r1.getRight(), r1.getBottom());
            pu8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, pu8Var.n.P);
            canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), pu8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}
