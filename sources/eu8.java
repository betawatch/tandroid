// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class eu8 extends ru8 {
    public final /* synthetic */ m82 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eu8(m82 m82Var, Context context) {
        super(context);
        this.R = m82Var;
    }

    @Override // ru8, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        fu8 fu8Var = (fu8) this.R.e;
        if (this.r.getVisibility() == 0) {
            RectF rectF = nm.P;
            rectF.set(r1.getLeft(), r1.getTop(), r1.getRight(), r1.getBottom());
            fu8Var.n.r0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, fu8Var.n.S);
            canvas.drawRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), fu8Var.n.r0.f);
        }
        super.dispatchDraw(canvas);
    }
}
