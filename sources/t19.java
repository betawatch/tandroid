// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class t19 extends i29 {
    public final /* synthetic */ u19 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t19(u19 u19Var, Context context) {
        super(context);
        this.R = u19Var;
    }

    @Override // i29, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        v19 v19Var = this.R.d;
        if (this.r.getVisibility() == 0) {
            RectF rectF = cn.P;
            rectF.set(r1.getLeft(), r1.getTop(), r1.getRight(), r1.getBottom());
            v19Var.n.r0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, v19Var.n.S);
            canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), v19Var.n.r0.f);
        }
        super.dispatchDraw(canvas);
    }
}
