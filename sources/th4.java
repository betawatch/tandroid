// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class th4 extends un {
    public final Paint s;
    public final /* synthetic */ uh4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public th4(uh4 uh4Var, Context context) {
        super(context, false, true, true);
        this.w = uh4Var;
        this.s = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        uh4 uh4Var = this.w;
        int a = uh4Var.x.a(uh4Var.w, false);
        setTextColor(a);
        int p1 = wtb.p1(wtb.I.o() ? 0.2f : 0.1f, a);
        Paint paint = this.s;
        paint.setColor(p1);
        RectF rectF = ol.P;
        rectF.set((getWidth() - getDrawable().c()) - ol.O(9.32f), (getHeight() - ol.O(14.66f)) / 2.0f, getWidth(), (ol.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}
