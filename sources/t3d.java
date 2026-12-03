// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public abstract class t3d extends Drawable {
    private final Path a = new Path();
    public final Paint b;
    public final um c;

    public t3d() {
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.c = new um(new hqc(this, (byte) 25), 350L, k63.h, 0);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float d = this.c.d(true);
        float centerX = getBounds().centerX();
        float centerY = getBounds().centerY();
        float width = getBounds().width();
        float f = 0.57f * width;
        this.a.rewind();
        float f2 = f / 2.0f;
        this.a.moveTo(centerX - pl.T1(f2, (-f) / 2.0f, d), centerY);
        float f3 = f2 + centerX;
        this.a.lineTo(f3, centerY);
        float f4 = f3 - (0.27f * width);
        float f5 = (0.54f * width) / 2.0f;
        this.a.moveTo(f4, centerY - f5);
        this.a.lineTo(f3, centerY);
        this.a.lineTo(f4, f5 + centerY);
        canvas.save();
        float M = pl.M(2.0f);
        Paint paint = this.b;
        paint.setStrokeWidth(M);
        canvas.translate(0.0f, (-width) * 0.1f * d);
        canvas.rotate(d * 90.0f, centerX, centerY);
        canvas.drawPath(this.a, paint);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return pl.M(24.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return pl.M(24.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
