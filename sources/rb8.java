// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rb8 extends k67 {
    public final /* synthetic */ wc8 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb8(wc8 wc8Var, Context context, long j, e eVar, w73 w73Var) {
        super(context, j, 0L, eVar, w73Var);
        this.W = wc8Var;
    }

    @Override // k67
    public final void f(Canvas canvas, Rect rect, float f) {
        wc8 wc8Var = this.W;
        rp rpVar = wc8Var.J1;
        rpVar.j(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = pl.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) rpVar.a);
        canvas.drawRoundRect(rectF, f, f, wc8Var.h2);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, wc8Var.v0.e("paintDivider"));
        }
    }
}
