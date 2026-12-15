// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class aj4 extends jo {
    public final Paint s;
    public final /* synthetic */ bj4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj4(bj4 bj4Var, Context context) {
        super(context, false, true, true);
        this.w = bj4Var;
        this.s = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        bj4 bj4Var = this.w;
        int a = bj4Var.x.a(bj4Var.w, false);
        setTextColor(a);
        int p1 = cyb.p1(cyb.I.o() ? 0.2f : 0.1f, a);
        Paint paint = this.s;
        paint.setColor(p1);
        RectF rectF = bm.P;
        rectF.set((getWidth() - getDrawable().c()) - bm.O(9.32f), (getHeight() - bm.O(14.66f)) / 2.0f, getWidth(), (bm.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}
