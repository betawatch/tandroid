// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.widget.TextView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class n91 extends TextView {
    public final Paint a;
    public final /* synthetic */ atb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n91(Context context, atb atbVar) {
        super(context);
        this.b = atbVar;
        this.a = new Paint(1);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int p1 = etb.p1(0.8f, etb.v0(etb.z6, this.b));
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
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - f) - gl.M(8.0f), height, paint);
        canvas.drawLine((getWidth() / 2.0f) + f + gl.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}
