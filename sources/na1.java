// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.widget.TextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class na1 extends TextView {
    public final Paint a;
    public final /* synthetic */ ayb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na1(Context context, ayb aybVar) {
        super(context);
        this.b = aybVar;
        this.a = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int p1 = eyb.p1(0.8f, eyb.u0(eyb.t6, this.b));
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
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - f) - bm.M(8.0f), height, paint);
        canvas.drawLine((getWidth() / 2.0f) + f + bm.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}
