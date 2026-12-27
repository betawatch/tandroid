// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class p19 extends e29 {
    public final /* synthetic */ q19 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p19(q19 q19Var, Context context) {
        super(context);
        this.R = q19Var;
    }

    @Override // e29, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        r19 r19Var = this.R.d;
        if (this.r.getVisibility() == 0) {
            RectF rectF = an.P;
            rectF.set(r1.getLeft(), r1.getTop(), r1.getRight(), r1.getBottom());
            r19Var.n.r0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, r19Var.n.S);
            canvas.drawRoundRect(rectF, an.M(6.0f), an.M(6.0f), r19Var.n.r0.f);
        }
        super.dispatchDraw(canvas);
    }
}
