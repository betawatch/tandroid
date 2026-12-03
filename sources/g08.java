// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class g08 extends View {
    public final Paint a;
    public float b;

    public g08(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(pl.M(2.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint paint = this.a;
        canvas.drawLine((getWidth() / 2.0f) + pl.M(pl.T1(-6.7f, -7.0f, this.b)), (getHeight() / 2.0f) + pl.M(pl.T1(0.71f, 0.0f, this.b)), (getWidth() / 2.0f) + pl.M(pl.T1(-2.45f, 7.0f, this.b)), (getHeight() / 2.0f) + pl.M(pl.T1(4.79f, 0.0f, this.b)), paint);
        canvas.drawLine((getWidth() / 2.0f) + pl.M(pl.T1(-2.45f, 0.0f, this.b)), (getHeight() / 2.0f) + pl.M(pl.T1(4.79f, 7.0f, this.b)), (getWidth() / 2.0f) + pl.M(pl.T1(6.59f, 0.0f, this.b)), (getHeight() / 2.0f) + pl.M(pl.T1(-4.27f, -7.0f, this.b)), paint);
    }

    public void setProgress(float f) {
        this.b = f;
        invalidate();
    }
}
