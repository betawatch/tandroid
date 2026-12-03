// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class uh4 extends vn {
    public final Paint s;
    public final /* synthetic */ vh4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uh4(vh4 vh4Var, Context context) {
        super(context, false, true, true);
        this.w = vh4Var;
        this.s = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        vh4 vh4Var = this.w;
        int a = vh4Var.x.a(vh4Var.w, false);
        setTextColor(a);
        int p1 = wtb.p1(wtb.I.o() ? 0.2f : 0.1f, a);
        Paint paint = this.s;
        paint.setColor(p1);
        RectF rectF = pl.P;
        rectF.set((getWidth() - getDrawable().c()) - pl.O(9.32f), (getHeight() - pl.O(14.66f)) / 2.0f, getWidth(), (pl.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, pl.M(4.0f), pl.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}
