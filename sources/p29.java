// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class p29 extends e39 {
    public final /* synthetic */ q29 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p29(q29 q29Var, Context context) {
        super(context);
        this.R = q29Var;
    }

    @Override // e39, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        r29 r29Var = this.R.d;
        if (this.r.getVisibility() == 0) {
            RectF rectF = an.P;
            rectF.set(r1.getLeft(), r1.getTop(), r1.getRight(), r1.getBottom());
            r29Var.n.r0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, r29Var.n.S);
            canvas.drawRoundRect(rectF, an.M(6.0f), an.M(6.0f), r29Var.n.r0.f);
        }
        super.dispatchDraw(canvas);
    }
}
