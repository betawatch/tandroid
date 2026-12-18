// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class eb1 extends TextView {
    public final Paint a;
    public final /* synthetic */ f6c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb1(Context context, f6c f6cVar) {
        super(context);
        this.b = f6cVar;
        this.a = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int p1 = j6c.p1(0.8f, j6c.u0(j6c.t6, this.b));
        Paint paint = this.a;
        paint.setColor(p1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        float height = getHeight() / 2.0f;
        Layout layout = getLayout();
        int i = 0;
        for (int i2 = 0; i2 < layout.getLineCount(); i2++) {
            i = Math.max(i, (int) layout.getLineWidth(i2));
        }
        float f = i / 2.0f;
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - f) - cm.M(8.0f), height, paint);
        canvas.drawLine((getWidth() / 2.0f) + f + cm.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}
