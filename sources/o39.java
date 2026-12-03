// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class o39 extends Drawable {
    private Path a = new Path();
    public final Paint b = new Paint(1);
    public float c;

    public o39() {
        a();
    }

    public final void a() {
        int M = ol.M(18.0f);
        this.a.reset();
        float f = M >> 1;
        this.a.moveTo(f, ol.O(4.98f));
        this.a.lineTo(ol.O(4.95f), ol.O(9.0f));
        this.a.lineTo(M - ol.O(4.95f), ol.O(9.0f));
        this.a.lineTo(f, ol.O(4.98f));
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        Paint paint = this.b;
        paint.setStyle(style);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(ol.O(1.0f));
        this.c = ol.p;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.c != ol.p) {
            a();
        }
        canvas.save();
        canvas.translate(getBounds().left, getBounds().top);
        Path path = this.a;
        Paint paint = this.b;
        canvas.drawPath(path, paint);
        canvas.drawRect(ol.O(7.56f), ol.O(8.0f), ol.M(18.0f) - ol.O(7.56f), ol.O(11.1f), paint);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return ol.M(18.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return ol.M(18.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
