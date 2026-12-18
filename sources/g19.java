// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class g19 extends v19 {
    public final /* synthetic */ h19 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g19(h19 h19Var, Context context) {
        super(context);
        this.R = h19Var;
    }

    @Override // v19, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        i19 i19Var = this.R.d;
        if (this.r.getVisibility() == 0) {
            RectF rectF = cm.P;
            rectF.set(r1.getLeft(), r1.getTop(), r1.getRight(), r1.getBottom());
            i19Var.n.r0.d(0, 0.0f, 0, getMeasuredWidth(), -this.n.h, i19Var.n.S);
            canvas.drawRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), i19Var.n.r0.f);
        }
        super.dispatchDraw(canvas);
    }
}
