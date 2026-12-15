// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class un3 extends LinearLayout {
    Path a;
    public Paint b;

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int v0 = eyb.v0(null, eyb.X5, false);
        Paint paint = this.b;
        if (paint.getColor() != v0) {
            paint.setColor(v0);
        }
        canvas.drawPath(this.a, paint);
        super.onDraw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.rewind();
        RectF rectF = bm.P;
        rectF.set(bm.M(12.0f), bm.M(6.0f), getMeasuredWidth() - bm.M(12.0f), getMeasuredHeight() - bm.M(12.0f));
        this.a.addRoundRect(rectF, bm.M(10.0f), bm.M(10.0f), Path.Direction.CW);
    }
}
