// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class en3 extends LinearLayout {
    Path a;
    public Paint b;

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int x0 = svb.x0(null, svb.d6, false);
        Paint paint = this.b;
        if (paint.getColor() != x0) {
            paint.setColor(x0);
        }
        canvas.drawPath(this.a, paint);
        super.onDraw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.rewind();
        RectF rectF = ul.P;
        rectF.set(ul.M(12.0f), ul.M(6.0f), getMeasuredWidth() - ul.M(12.0f), getMeasuredHeight() - ul.M(12.0f));
        this.a.addRoundRect(rectF, ul.M(10.0f), ul.M(10.0f), Path.Direction.CW);
    }
}
