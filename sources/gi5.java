// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gi5 extends TextView {
    public final RectF a;
    public final /* synthetic */ rk5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gi5(rk5 rk5Var, Context context) {
        super(context);
        this.b = rk5Var;
        this.a = new RectF();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.a;
        rectF.set(0.0f, 0.0f, width, height);
        canvas.drawRoundRect(rectF, cm.M(12.0f), cm.M(12.0f), this.b.Y2);
        super.onDraw(canvas);
    }
}
