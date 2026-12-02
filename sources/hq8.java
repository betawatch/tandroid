// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class hq8 extends wq8 {
    public final /* synthetic */ iq8 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hq8(iq8 iq8Var, Context context) {
        super(context);
        this.O = iq8Var;
    }

    @Override // wq8, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        jq8 jq8Var = this.O.d;
        if (this.r.getVisibility() == 0) {
            RectF rectF = gl.P;
            rectF.set(r1.getLeft(), r1.getTop(), r1.getRight(), r1.getBottom());
            jq8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, jq8Var.n.P);
            canvas.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), jq8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}
