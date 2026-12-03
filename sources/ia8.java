// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class ia8 extends a67 {
    public final /* synthetic */ ob8 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia8(ob8 ob8Var, Context context, long j, e eVar, x73 x73Var) {
        super(context, j, 0L, eVar, x73Var);
        this.W = ob8Var;
    }

    @Override // a67
    public final void f(Canvas canvas, Rect rect, float f) {
        ob8 ob8Var = this.W;
        rp rpVar = ob8Var.J1;
        rpVar.j(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = pl.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) rpVar.a);
        canvas.drawRoundRect(rectF, f, f, ob8Var.h2);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, ob8Var.v0.e("paintDivider"));
        }
    }
}
