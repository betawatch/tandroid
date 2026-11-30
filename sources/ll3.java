// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ll3 extends LinearLayout {
    Path a;
    public Paint b;

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int w0 = pqb.w0(null, pqb.d6, false);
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
