// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nn4 extends ip {
    public final Paint s;
    public final /* synthetic */ on4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nn4(on4 on4Var, Context context) {
        super(context, false, true, true);
        this.w = on4Var;
        this.s = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        on4 on4Var = this.w;
        int a = on4Var.x.a(on4Var.w, false);
        setTextColor(a);
        int q1 = fqd.q1(fqd.I.o() ? 0.2f : 0.1f, a);
        Paint paint = this.s;
        paint.setColor(q1);
        RectF rectF = an.P;
        rectF.set((getWidth() - getDrawable().c()) - an.O(9.32f), (getHeight() - an.O(14.66f)) / 2.0f, getWidth(), (an.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}
