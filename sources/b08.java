// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class b08 extends View {
    public final Paint a;
    public float b;

    public b08(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(ol.M(2.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint paint = this.a;
        canvas.drawLine((getWidth() / 2.0f) + ol.M(ol.S1(-5.33f, -4.0f, this.b)), (getHeight() / 2.0f) + ol.M(ol.S1(5.33f, 0.0f, this.b)), (getWidth() / 2.0f) + ol.M(ol.S1(5.33f, 3.0f, this.b)), (getHeight() / 2.0f) + ol.M(ol.S1(-5.33f, -7.0f, this.b)), paint);
        canvas.drawLine((getWidth() / 2.0f) + ol.M(ol.S1(5.33f, 3.0f, this.b)), (getHeight() / 2.0f) + ol.M(ol.S1(5.33f, 7.0f, this.b)), (getWidth() / 2.0f) + ol.M(ol.S1(-5.33f, -4.0f, this.b)), (getHeight() / 2.0f) + ol.M(ol.S1(-5.33f, 0.0f, this.b)), paint);
    }

    public void setProgress(float f) {
        this.b = f;
        invalidate();
    }
}
