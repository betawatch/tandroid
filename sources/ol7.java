// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ol7 extends Drawable {
    private final Path a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public boolean e;
    public final tm f;

    public ol7() {
        Path path = new Path();
        this.a = path;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        Paint paint3 = new Paint(1);
        this.d = paint3;
        this.f = new tm(new nf7(this, (byte) 3), 320L, j63.h, 0);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(-1);
        paint2.setPathEffect(new CornerPathEffect(ol.O(2.0f)));
        paint2.setColor(-1);
        paint3.setStyle(style);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        path.moveTo(-ol.O(3.75f), -ol.O(5.4166f));
        path.lineTo(ol.O(3.75f), 0.0f);
        path.lineTo(-ol.O(3.75f), ol.O(5.4166f));
        path.close();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        float O = ol.O(1.66f);
        Paint paint = this.b;
        paint.setStrokeWidth(O);
        float O2 = ol.O(3.32f);
        Paint paint2 = this.d;
        paint2.setStrokeWidth(O2);
        float d = this.f.d(this.e);
        float centerX = getBounds().centerX();
        float centerY = getBounds().centerY();
        float O3 = ol.O(10.66f);
        RectF rectF = ol.P;
        rectF.set(centerX - O3, centerY - O3, centerX + O3, O3 + centerY);
        canvas.drawRoundRect(rectF, ol.O(8.33f), ol.O(8.33f), paint);
        if (d > 0.0f) {
            canvas.saveLayerAlpha(rectF, ds7.d4, 31);
        } else {
            canvas.save();
        }
        canvas.save();
        canvas.translate(ol.O(1.0f) + centerX, centerY - ol.O(0.5f));
        canvas.drawPath(this.a, this.c);
        canvas.restore();
        if (d <= 0.0f) {
            canvas2 = canvas;
        } else if (this.e) {
            canvas2 = canvas;
            canvas2.drawLine(centerX - ol.O(8.33f), centerY - ol.O(8.33f), cq1.e(16.66f, d, centerX - ol.O(8.33f)), cq1.e(16.66f, d, centerY - ol.O(8.33f)), paint2);
            canvas2.drawLine(centerX - ol.O(8.33f), centerY - ol.O(8.33f), cq1.e(16.66f, d, centerX - ol.O(8.33f)), cq1.e(16.66f, d, centerY - ol.O(8.33f)), paint);
        } else {
            canvas2 = canvas;
            canvas2.drawLine(ol.O(8.33f) + centerX, ol.O(8.33f) + centerY, (ol.O(8.33f) + centerX) - (ol.O(16.66f) * d), (ol.O(8.33f) + centerY) - (ol.O(16.66f) * d), paint2);
            canvas2.drawLine(ol.O(8.33f) + centerX, ol.O(8.33f) + centerY, (ol.O(8.33f) + centerX) - (ol.O(16.66f) * d), (ol.O(8.33f) + centerY) - (ol.O(16.66f) * d), paint);
        }
        canvas2.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return ol.M(24.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return ol.M(24.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.b.setAlpha(i);
        this.c.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.c.setColorFilter(colorFilter);
        this.b.setColorFilter(colorFilter);
    }
}
