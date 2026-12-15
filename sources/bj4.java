// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class bj4 extends jo {
    public final Paint s;
    public final /* synthetic */ cj4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj4(cj4 cj4Var, Context context) {
        super(context, false, true, true);
        this.w = cj4Var;
        this.s = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        cj4 cj4Var = this.w;
        int a = cj4Var.x.a(cj4Var.w, false);
        setTextColor(a);
        int p1 = gyb.p1(gyb.I.o() ? 0.2f : 0.1f, a);
        Paint paint = this.s;
        paint.setColor(p1);
        RectF rectF = bm.P;
        rectF.set((getWidth() - getDrawable().c()) - bm.O(9.32f), (getHeight() - bm.O(14.66f)) / 2.0f, getWidth(), (bm.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}
