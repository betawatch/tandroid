// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class eg4 extends in {
    public final Paint s;
    public final /* synthetic */ fg4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eg4(fg4 fg4Var, Context context) {
        super(context, false, true, true);
        this.w = fg4Var;
        this.s = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        fg4 fg4Var = this.w;
        int a = fg4Var.x.a(fg4Var.w, false);
        setTextColor(a);
        int p1 = xrb.p1(xrb.I.o() ? 0.2f : 0.1f, a);
        Paint paint = this.s;
        paint.setColor(p1);
        RectF rectF = hl.P;
        rectF.set((getWidth() - getDrawable().c()) - hl.O(9.32f), (getHeight() - hl.O(14.66f)) / 2.0f, getWidth(), (hl.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}
