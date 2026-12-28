// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hga extends eab {
    public boolean a = false;
    public long b = 0;
    public boolean c = false;
    public float d;
    public final Paint e;

    public hga(boolean z) {
        if (z) {
            Paint paint = new Paint(1);
            this.e = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(nm.M(2.0f));
        }
    }

    @Override // eab
    public final void b(int i) {
        Paint paint = this.e;
        if (paint != null) {
            paint.setColor(i);
        }
    }

    @Override // eab
    public final void c(boolean z) {
        this.a = z;
    }

    @Override // eab
    public final void d() {
        this.b = System.currentTimeMillis();
        this.c = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint = this.e;
        if (paint == null) {
            paint = aje.b2;
        }
        Paint paint2 = paint;
        int i = 0;
        while (i < 3) {
            if (i == 0) {
                paint2.setAlpha((int) (this.d * 255.0f));
            } else if (i == 2) {
                paint2.setAlpha((int) ((1.0f - this.d) * 255.0f));
            } else {
                paint2.setAlpha(yv7.d4);
            }
            float M = (nm.M(5.0f) * i) + (nm.M(5.0f) * this.d);
            float f = 8.0f;
            Canvas canvas2 = canvas;
            canvas2.drawLine(M, nm.M(this.a ? 3.0f : 4.0f), M + nm.M(4.0f), nm.M(this.a ? 7.0f : 8.0f), paint2);
            float M2 = nm.M(this.a ? 11.0f : 12.0f);
            float M3 = M + nm.M(4.0f);
            if (this.a) {
                f = 7.0f;
            }
            canvas2.drawLine(M, M2, M3, nm.M(f), paint2);
            i++;
            canvas = canvas2;
        }
        if (!this.c) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.b;
        this.b = currentTimeMillis;
        if (j > 50) {
            j = 50;
        }
        this.d = (j / 500.0f) + this.d;
        while (true) {
            float f2 = this.d;
            if (f2 <= 1.0f) {
                a();
                return;
            }
            this.d = f2 - 1.0f;
        }
    }

    @Override // eab
    public final void e() {
        this.c = false;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return nm.M(14.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return nm.M(18.0f);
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
