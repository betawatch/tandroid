// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class tn4 extends kp {
    public final Paint s;
    public final /* synthetic */ un4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tn4(un4 un4Var, Context context) {
        super(context, false, true, true);
        this.w = un4Var;
        this.s = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        un4 un4Var = this.w;
        int a = un4Var.x.a(un4Var.w, false);
        setTextColor(a);
        int q1 = d7c.q1(d7c.I.o() ? 0.2f : 0.1f, a);
        Paint paint = this.s;
        paint.setColor(q1);
        RectF rectF = cn.P;
        rectF.set((getWidth() - getDrawable().c()) - cn.O(9.32f), (getHeight() - cn.O(14.66f)) / 2.0f, getWidth(), (cn.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, cn.M(4.0f), cn.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}
