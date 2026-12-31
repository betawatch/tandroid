// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qh4 extends xo {
    public final Paint s;
    public final /* synthetic */ rh4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qh4(rh4 rh4Var, Context context) {
        super(context, false, true, true);
        this.w = rh4Var;
        this.s = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        rh4 rh4Var = this.w;
        int a = rh4Var.x.a(rh4Var.w, false);
        setTextColor(a);
        int q1 = ave.q1(ave.I.o() ? 0.2f : 0.1f, a);
        Paint paint = this.s;
        paint.setColor(q1);
        RectF rectF = pm.P;
        rectF.set((getWidth() - getDrawable().c()) - pm.O(9.32f), (getHeight() - pm.O(14.66f)) / 2.0f, getWidth(), (pm.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}
