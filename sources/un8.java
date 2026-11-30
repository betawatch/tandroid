// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class un8 extends jo8 {
    public final /* synthetic */ vn8 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un8(vn8 vn8Var, Context context) {
        super(context);
        this.O = vn8Var;
    }

    @Override // jo8, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        wn8 wn8Var = this.O.d;
        if (this.r.getVisibility() == 0) {
            RectF rectF = gl.P;
            rectF.set(r1.getLeft(), r1.getTop(), r1.getRight(), r1.getBottom());
            wn8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, wn8Var.n.P);
            canvas.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), wn8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}
