// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class bm8 extends df7 {
    public final /* synthetic */ fn8 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm8(fn8 fn8Var, Context context, long j, e eVar, ua3 ua3Var) {
        super(context, j, 0L, eVar, ua3Var);
        this.c0 = fn8Var;
    }

    @Override // df7
    public final void f(Canvas canvas, Rect rect, float f) {
        fn8 fn8Var = this.c0;
        dr drVar = fn8Var.t1;
        drVar.j(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = an.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) drVar.a);
        canvas.drawRoundRect(rectF, f, f, fn8Var.R1);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, fn8Var.f0.c("paintDivider"));
        }
    }
}
