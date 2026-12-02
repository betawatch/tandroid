// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class qp8 extends yr {
    public w0b e;
    public Paint f;
    public float h;

    @Override // yr, android.view.View
    public final void draw(Canvas canvas) {
        int M = ol.M(10.0f);
        w0b w0bVar = this.e;
        w0bVar.c.set(ol.M(5.0f), ol.M(5.0f), getMeasuredWidth() - ol.M(5.0f), getMeasuredHeight() - ol.M(5.0f));
        float f = -M;
        w0bVar.a.set(f, f, getWidth() + M, getHeight() + M);
        canvas.save();
        float f2 = 1.0f - this.h;
        canvas.scale(f2, f2, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        w0bVar.d(canvas);
        canvas.restore();
        invalidate();
        RectF rectF = ol.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, ol.M(18.0f), ol.M(18.0f), this.f);
        super.draw(canvas);
    }
}
