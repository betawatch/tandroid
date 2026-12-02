// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class s98 extends f57 {
    public final /* synthetic */ ya8 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s98(ya8 ya8Var, Context context, long j, e eVar, d73 d73Var) {
        super(context, j, 0L, eVar, d73Var);
        this.W = ya8Var;
    }

    @Override // f57
    public final void f(Canvas canvas, Rect rect, float f) {
        ya8 ya8Var = this.W;
        dp dpVar = ya8Var.F1;
        dpVar.j(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = gl.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) dpVar.a);
        canvas.drawRoundRect(rectF, f, f, ya8Var.d2);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, ya8Var.r0.e("paintDivider"));
        }
    }
}
