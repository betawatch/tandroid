// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class g88 extends b37 {
    public final /* synthetic */ f98 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g88(f98 f98Var, Context context, long j, e eVar, e53 e53Var) {
        super(context, j, 0L, eVar, e53Var);
        this.c0 = f98Var;
    }

    @Override // b37
    public final void f(Canvas canvas, Rect rect, float f) {
        f98 f98Var = this.c0;
        sq sqVar = f98Var.t1;
        sqVar.m(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = pm.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) sqVar.a);
        canvas.drawRoundRect(rectF, f, f, f98Var.R1);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, f98Var.f0.c("paintDivider"));
        }
    }
}
