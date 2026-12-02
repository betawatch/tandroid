// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class fm3 extends LinearLayout {
    Path a;
    public Paint b;

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int w0 = etb.w0(null, etb.d6, false);
        Paint paint = this.b;
        if (paint.getColor() != w0) {
            paint.setColor(w0);
        }
        canvas.drawPath(this.a, paint);
        super.onDraw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.rewind();
        RectF rectF = gl.P;
        rectF.set(gl.M(12.0f), gl.M(6.0f), getMeasuredWidth() - gl.M(12.0f), getMeasuredHeight() - gl.M(12.0f));
        this.a.addRoundRect(rectF, gl.M(10.0f), gl.M(10.0f), Path.Direction.CW);
    }
}
