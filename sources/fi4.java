// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fi4 extends vn {
    public final Paint s;
    public final /* synthetic */ gi4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fi4(gi4 gi4Var, Context context) {
        super(context, false, true, true);
        this.w = gi4Var;
        this.s = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        gi4 gi4Var = this.w;
        int a = gi4Var.x.a(gi4Var.w, false);
        setTextColor(a);
        int p1 = lvb.p1(lvb.I.o() ? 0.2f : 0.1f, a);
        Paint paint = this.s;
        paint.setColor(p1);
        RectF rectF = pl.P;
        rectF.set((getWidth() - getDrawable().c()) - pl.O(9.32f), (getHeight() - pl.O(14.66f)) / 2.0f, getWidth(), (pl.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, pl.M(4.0f), pl.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}
