// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ce8 extends j87 {
    public final /* synthetic */ hf8 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce8(hf8 hf8Var, Context context, long j, e eVar, s83 s83Var) {
        super(context, j, 0L, eVar, s83Var);
        this.W = hf8Var;
    }

    @Override // j87
    public final void f(Canvas canvas, Rect rect, float f) {
        hf8 hf8Var = this.W;
        eq eqVar = hf8Var.q1;
        eqVar.j(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = bm.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) eqVar.a);
        canvas.drawRoundRect(rectF, f, f, hf8Var.O1);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, hf8Var.c0.c("paintDivider"));
        }
    }
}
