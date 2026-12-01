// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class gq8 extends vq8 {
    public final /* synthetic */ hq8 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gq8(hq8 hq8Var, Context context) {
        super(context);
        this.O = hq8Var;
    }

    @Override // vq8, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        iq8 iq8Var = this.O.d;
        if (this.r.getVisibility() == 0) {
            RectF rectF = gl.P;
            rectF.set(r1.getLeft(), r1.getTop(), r1.getRight(), r1.getBottom());
            iq8Var.n.o0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, iq8Var.n.P);
            canvas.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), iq8Var.n.o0.f);
        }
        super.dispatchDraw(canvas);
    }
}
