// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class fm8 extends mf7 {
    public final /* synthetic */ jn8 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fm8(jn8 jn8Var, Context context, long j, e eVar, cb3 cb3Var) {
        super(context, j, 0L, eVar, cb3Var);
        this.c0 = jn8Var;
    }

    @Override // mf7
    public final void f(Canvas canvas, Rect rect, float f) {
        jn8 jn8Var = this.c0;
        fr frVar = jn8Var.t1;
        frVar.j(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = cn.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) frVar.a);
        canvas.drawRoundRect(rectF, f, f, jn8Var.R1);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, jn8Var.f0.c("paintDivider"));
        }
    }
}
