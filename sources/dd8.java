// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class dd8 extends u77 {
    public final /* synthetic */ ie8 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd8(ie8 ie8Var, Context context, long j, e eVar, g83 g83Var) {
        super(context, j, 0L, eVar, g83Var);
        this.W = ie8Var;
    }

    @Override // u77
    public final void f(Canvas canvas, Rect rect, float f) {
        ie8 ie8Var = this.W;
        dq dqVar = ie8Var.p1;
        dqVar.j(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = bm.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) dqVar.a);
        canvas.drawRoundRect(rectF, f, f, ie8Var.N1);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, ie8Var.b0.e("paintDivider"));
        }
    }
}
