// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class oc9 extends Drawable {
    public final View a;
    public final Paint b;
    private final Path c;
    public int d;
    public boolean e;
    public final gn f;

    public oc9(View view) {
        Paint paint = new Paint(1);
        this.b = paint;
        Path path = new Path();
        this.c = path;
        this.d = xw7.d4;
        this.a = view;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(bm.M(1.0f));
        this.f = new gn(view, 0L, 350L, a73.h);
        float O = bm.O(4.66f);
        float O2 = bm.O(2.16f);
        path.rewind();
        path.moveTo(O / 2.0f, 0.0f);
        float f = (-O) / 2.0f;
        path.lineTo(f, 0.0f);
        float f2 = f + O2;
        path.lineTo(f2, -O2);
        path.moveTo(f, 0.0f);
        path.lineTo(f2, O2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int centerX = getBounds().centerX();
        int centerY = getBounds().centerY();
        float e = this.f.e(this.e);
        float O = bm.O(2.51f);
        canvas.save();
        canvas.translate(centerX, centerY);
        canvas.save();
        canvas.translate(O, O);
        canvas.rotate(45.0f);
        canvas.scale(bm.V1(-1.0f, 1.0f, e), 1.0f);
        Path path = this.c;
        Paint paint = this.b;
        canvas.drawPath(path, paint);
        canvas.restore();
        canvas.save();
        float f = -O;
        canvas.translate(f, f);
        canvas.rotate(225.0f);
        canvas.scale(bm.V1(-1.0f, 1.0f, e), 1.0f);
        canvas.drawPath(this.c, paint);
        canvas.restore();
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.d = i;
        this.b.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
