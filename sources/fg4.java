// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fg4 extends jo {
    public final Paint s;
    public final /* synthetic */ gg4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg4(gg4 gg4Var, Context context) {
        super(context, false, true, true);
        this.w = gg4Var;
        this.s = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        gg4 gg4Var = this.w;
        int a = gg4Var.x.a(gg4Var.w, false);
        setTextColor(a);
        int p1 = brb.p1(brb.I.o() ? 0.2f : 0.1f, a);
        Paint paint = this.s;
        paint.setColor(p1);
        RectF rectF = hm.P;
        rectF.set((getWidth() - getDrawable().c()) - hm.N(9.32f), (getHeight() - hm.N(14.66f)) / 2.0f, getWidth(), (hm.N(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, hm.L(4.0f), hm.L(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}
