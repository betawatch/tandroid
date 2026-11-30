// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class o88 extends h47 {
    public final /* synthetic */ t98 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o88(t98 t98Var, Context context, long j, e eVar, j63 j63Var) {
        super(context, j, 0L, eVar, j63Var);
        this.W = t98Var;
    }

    @Override // h47
    public final void f(Canvas canvas, Rect rect, float f) {
        t98 t98Var = this.W;
        ep epVar = t98Var.F1;
        epVar.j(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = hl.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) epVar.a);
        canvas.drawRoundRect(rectF, f, f, t98Var.d2);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, t98Var.r0.d("paintDivider"));
        }
    }
}
