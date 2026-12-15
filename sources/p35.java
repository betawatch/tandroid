// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class p35 extends Drawable {
    public final int a;
    public final RectF b;
    public final Path c;
    public final Paint d;
    public final v9b e;
    public boolean f;
    public ll4 g;
    public bi3 h;
    public boolean i;

    public p35(int i, int i2, boolean z) {
        this.b = new RectF();
        this.c = new Path();
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = i;
        paint.setColor(i2);
        if (!z || Build.VERSION.SDK_INT < 29) {
            this.e = null;
        } else {
            this.e = new v9b(1, 25);
        }
    }

    public final void a() {
        boolean z = this.e != null && this.i && ze6.e(131072);
        if (this.f == z) {
            return;
        }
        this.f = z;
        if (z) {
            tj2 d = tj2.d();
            ll4 ll4Var = new ll4(this, (byte) 23);
            this.g = ll4Var;
            d.a(15, ll4Var);
        } else {
            tj2.d().g(this.g);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.drawPath(this.c, this.d);
        v9b v9bVar = this.e;
        if (v9bVar != null) {
            if (this.f || !this.i) {
                canvas.save();
                canvas.clipPath(this.c);
                if (this.g == null) {
                    v9bVar.d();
                }
                v9bVar.a(canvas, this.a);
                canvas.restore();
                if (this.g == null) {
                    invalidateSelf();
                }
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        float min = Math.min(rect.width(), rect.height()) / 2.0f;
        RectF rectF = this.b;
        rectF.set(rect);
        this.c.rewind();
        this.c.addRoundRect(rectF, min, min, Path.Direction.CW);
        v9b v9bVar = this.e;
        if (v9bVar != null) {
            v9bVar.g(rectF);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.d.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.d.setColorFilter(colorFilter);
    }

    public p35(int i) {
        this(hp2.o(i, 128), i, true);
    }
}
