// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class on4 extends ip {
    public final Paint s;
    public final /* synthetic */ pn4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public on4(pn4 pn4Var, Context context) {
        super(context, false, true, true);
        this.w = pn4Var;
        this.s = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        pn4 pn4Var = this.w;
        int a = pn4Var.x.a(pn4Var.w, false);
        setTextColor(a);
        int q1 = ord.q1(ord.I.o() ? 0.2f : 0.1f, a);
        Paint paint = this.s;
        paint.setColor(q1);
        RectF rectF = an.P;
        rectF.set((getWidth() - getDrawable().c()) - an.O(9.32f), (getHeight() - an.O(14.66f)) / 2.0f, getWidth(), (an.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}
