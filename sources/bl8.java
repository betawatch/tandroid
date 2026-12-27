// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class bl8 extends pe7 {
    public final /* synthetic */ fm8 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bl8(fm8 fm8Var, Context context, long j, e eVar, ta3 ta3Var) {
        super(context, j, 0L, eVar, ta3Var);
        this.c0 = fm8Var;
    }

    @Override // pe7
    public final void f(Canvas canvas, Rect rect, float f) {
        fm8 fm8Var = this.c0;
        dr drVar = fm8Var.t1;
        drVar.j(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = an.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) drVar.a);
        canvas.drawRoundRect(rectF, f, f, fm8Var.R1);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, fm8Var.f0.c("paintDivider"));
        }
    }
}
