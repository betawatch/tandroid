// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qm4 extends ko {
    public final Paint s;
    public final /* synthetic */ rm4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qm4(rm4 rm4Var, Context context) {
        super(context, false, true, true);
        this.w = rm4Var;
        this.s = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        rm4 rm4Var = this.w;
        int a = rm4Var.x.a(rm4Var.w, false);
        setTextColor(a);
        int p1 = j6c.p1(j6c.I.o() ? 0.2f : 0.1f, a);
        Paint paint = this.s;
        paint.setColor(p1);
        RectF rectF = cm.P;
        rectF.set((getWidth() - getDrawable().c()) - cm.O(9.32f), (getHeight() - cm.O(14.66f)) / 2.0f, getWidth(), (cm.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}
