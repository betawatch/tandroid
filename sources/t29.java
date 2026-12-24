// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class t29 extends i39 {
    public final /* synthetic */ u29 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t29(u29 u29Var, Context context) {
        super(context);
        this.R = u29Var;
    }

    @Override // i39, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        v29 v29Var = this.R.d;
        if (this.r.getVisibility() == 0) {
            RectF rectF = cn.P;
            rectF.set(r1.getLeft(), r1.getTop(), r1.getRight(), r1.getBottom());
            v29Var.n.r0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, v29Var.n.S);
            canvas.drawRoundRect(rectF, cn.M(6.0f), cn.M(6.0f), v29Var.n.r0.f);
        }
        super.dispatchDraw(canvas);
    }
}
