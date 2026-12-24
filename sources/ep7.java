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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ep7 extends Drawable {
    private final Path a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public boolean e;
    public final gn f;

    public ep7() {
        Path path = new Path();
        this.a = path;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        Paint paint3 = new Paint(1);
        this.d = paint3;
        this.f = new gn(new hb7(this, (byte) 7), 320L, a73.h, 0);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(-1);
        paint2.setPathEffect(new CornerPathEffect(bm.O(2.0f)));
        paint2.setColor(-1);
        paint3.setStyle(style);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        path.moveTo(-bm.O(3.75f), -bm.O(5.4166f));
        path.lineTo(bm.O(3.75f), 0.0f);
        path.lineTo(-bm.O(3.75f), bm.O(5.4166f));
        path.close();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        float O = bm.O(1.66f);
        Paint paint = this.b;
        paint.setStrokeWidth(O);
        float O2 = bm.O(3.32f);
        Paint paint2 = this.d;
        paint2.setStrokeWidth(O2);
        float e = this.f.e(this.e);
        float centerX = getBounds().centerX();
        float centerY = getBounds().centerY();
        float O3 = bm.O(10.66f);
        RectF rectF = bm.P;
        rectF.set(centerX - O3, centerY - O3, centerX + O3, O3 + centerY);
        canvas.drawRoundRect(rectF, bm.O(8.33f), bm.O(8.33f), paint);
        if (e > 0.0f) {
            canvas.saveLayerAlpha(rectF, xw7.d4, 31);
        } else {
            canvas.save();
        }
        canvas.save();
        canvas.translate(bm.O(1.0f) + centerX, centerY - bm.O(0.5f));
        canvas.drawPath(this.a, this.c);
        canvas.restore();
        if (e <= 0.0f) {
            canvas2 = canvas;
        } else if (this.e) {
            canvas2 = canvas;
            canvas2.drawLine(centerX - bm.O(8.33f), centerY - bm.O(8.33f), xr1.h(16.66f, e, centerX - bm.O(8.33f)), xr1.h(16.66f, e, centerY - bm.O(8.33f)), paint2);
            canvas2.drawLine(centerX - bm.O(8.33f), centerY - bm.O(8.33f), xr1.h(16.66f, e, centerX - bm.O(8.33f)), xr1.h(16.66f, e, centerY - bm.O(8.33f)), paint);
        } else {
            canvas2 = canvas;
            canvas2.drawLine(bm.O(8.33f) + centerX, bm.O(8.33f) + centerY, (bm.O(8.33f) + centerX) - (bm.O(16.66f) * e), (bm.O(8.33f) + centerY) - (bm.O(16.66f) * e), paint2);
            canvas2.drawLine(bm.O(8.33f) + centerX, bm.O(8.33f) + centerY, (bm.O(8.33f) + centerX) - (bm.O(16.66f) * e), (bm.O(8.33f) + centerY) - (bm.O(16.66f) * e), paint);
        }
        canvas2.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return bm.M(24.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return bm.M(24.0f);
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
