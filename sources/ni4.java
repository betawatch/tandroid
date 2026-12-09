// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ni4 extends io {
    public final Paint s;
    public final /* synthetic */ oi4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni4(oi4 oi4Var, Context context) {
        super(context, false, true, true);
        this.w = oi4Var;
        this.s = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        oi4 oi4Var = this.w;
        int a = oi4Var.x.a(oi4Var.w, false);
        setTextColor(a);
        int r1 = nwb.r1(nwb.I.o() ? 0.2f : 0.1f, a);
        Paint paint = this.s;
        paint.setColor(r1);
        RectF rectF = bm.P;
        rectF.set((getWidth() - getDrawable().c()) - bm.O(9.32f), (getHeight() - bm.O(14.66f)) / 2.0f, getWidth(), (bm.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}
