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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fv7 extends Drawable {
    private final Path a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public boolean e;
    public final io f;

    public fv7() {
        Path path = new Path();
        this.a = path;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        Paint paint3 = new Paint(1);
        this.d = paint3;
        this.f = new io(new j57(this, (byte) 13), 320L, m93.h, 0);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(-1);
        paint2.setPathEffect(new CornerPathEffect(cn.O(2.0f)));
        paint2.setColor(-1);
        paint3.setStyle(style);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        path.moveTo(-cn.O(3.75f), -cn.O(5.4166f));
        path.lineTo(cn.O(3.75f), 0.0f);
        path.lineTo(-cn.O(3.75f), cn.O(5.4166f));
        path.close();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        float O = cn.O(1.66f);
        Paint paint = this.b;
        paint.setStrokeWidth(O);
        float O2 = cn.O(3.32f);
        Paint paint2 = this.d;
        paint2.setStrokeWidth(O2);
        float e = this.f.e(this.e);
        float centerX = getBounds().centerX();
        float centerY = getBounds().centerY();
        float O3 = cn.O(10.66f);
        RectF rectF = cn.P;
        rectF.set(centerX - O3, centerY - O3, centerX + O3, O3 + centerY);
        canvas.drawRoundRect(rectF, cn.O(8.33f), cn.O(8.33f), paint);
        if (e > 0.0f) {
            canvas.saveLayerAlpha(rectF, j38.d4, 31);
        } else {
            canvas.save();
        }
        canvas.save();
        canvas.translate(cn.O(1.0f) + centerX, centerY - cn.O(0.5f));
        canvas.drawPath(this.a, this.c);
        canvas.restore();
        if (e <= 0.0f) {
            canvas2 = canvas;
        } else if (this.e) {
            canvas2 = canvas;
            canvas2.drawLine(centerX - cn.O(8.33f), centerY - cn.O(8.33f), ds1.e(16.66f, e, centerX - cn.O(8.33f)), ds1.e(16.66f, e, centerY - cn.O(8.33f)), paint2);
            canvas2.drawLine(centerX - cn.O(8.33f), centerY - cn.O(8.33f), ds1.e(16.66f, e, centerX - cn.O(8.33f)), ds1.e(16.66f, e, centerY - cn.O(8.33f)), paint);
        } else {
            canvas2 = canvas;
            canvas2.drawLine(cn.O(8.33f) + centerX, cn.O(8.33f) + centerY, (cn.O(8.33f) + centerX) - (cn.O(16.66f) * e), (cn.O(8.33f) + centerY) - (cn.O(16.66f) * e), paint2);
            canvas2.drawLine(cn.O(8.33f) + centerX, cn.O(8.33f) + centerY, (cn.O(8.33f) + centerX) - (cn.O(16.66f) * e), (cn.O(8.33f) + centerY) - (cn.O(16.66f) * e), paint);
        }
        canvas2.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return cn.M(24.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return cn.M(24.0f);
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
