// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.widget.TextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dc1 extends TextView {
    public final Paint a;
    public final /* synthetic */ h8c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc1(Context context, h8c h8cVar) {
        super(context);
        this.b = h8cVar;
        this.a = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int q1 = l8c.q1(0.8f, l8c.u0(l8c.t6, this.b));
        Paint paint = this.a;
        paint.setColor(q1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        float height = getHeight() / 2.0f;
        Layout layout = getLayout();
        int i = 0;
        for (int i2 = 0; i2 < layout.getLineCount(); i2++) {
            i = Math.max(i, (int) layout.getLineWidth(i2));
        }
        float f = i / 2.0f;
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - f) - cn.M(8.0f), height, paint);
        canvas.drawLine((getWidth() / 2.0f) + f + cn.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}
