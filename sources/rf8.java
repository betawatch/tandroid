// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class rf8 extends l97 {
    public final /* synthetic */ vg8 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rf8(vg8 vg8Var, Context context, long j, e eVar, n83 n83Var) {
        super(context, j, 0L, eVar, n83Var);
        this.W = vg8Var;
    }

    @Override // l97
    public final void f(Canvas canvas, Rect rect, float f) {
        vg8 vg8Var = this.W;
        eq eqVar = vg8Var.q1;
        eqVar.j(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = bm.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) eqVar.a);
        canvas.drawRoundRect(rectF, f, f, vg8Var.O1);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, vg8Var.c0.c("paintDivider"));
        }
    }
}
