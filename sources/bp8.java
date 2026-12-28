// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class bp8 extends eab {
    public boolean a = false;
    public final Paint b = new Paint(1);
    public final int c = b6f.w0;
    public long d = 0;
    public boolean e = false;
    public final RectF f = new RectF();
    public float g;
    public final boolean h;
    public final wie i;

    public bp8(wie wieVar, boolean z) {
        this.h = z;
        this.i = wieVar;
    }

    @Override // eab
    public final void c(boolean z) {
        this.a = z;
    }

    @Override // eab
    public final void d() {
        this.d = System.currentTimeMillis();
        this.e = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int M = nm.M(10.0f);
        int M2 = ((nm.M(18.0f) - M) / 2) + getBounds().top;
        if (!this.a) {
            M2 += nm.M(1.0f);
        }
        int i = M2;
        boolean z = this.h;
        int u0 = aje.u0(z ? aje.j9 : aje.ja, this.i);
        Paint paint = this.b;
        paint.setColor(u0);
        RectF rectF = this.f;
        rectF.set(0.0f, i, M, i + M);
        float f = this.g;
        float f2 = 0.5f;
        int u = (int) (f < 0.5f ? g59.u(f, 0.5f, 1.0f, 35.0f) : ((f - 0.5f) * 35.0f) / 0.5f);
        int i2 = 0;
        while (i2 < 3) {
            float M3 = nm.M(9.2f) + (nm.M(5.0f) * i2);
            float M4 = nm.M(5.0f);
            float f3 = f2;
            float f4 = this.g;
            float f5 = M3 - (M4 * f4);
            if (i2 == 2) {
                paint.setAlpha(Math.min(yv7.d4, (int) ((f4 * 255.0f) / f3)));
            } else if (i2 != 0) {
                paint.setAlpha(yv7.d4);
            } else if (f4 > f3) {
                paint.setAlpha((int) ((1.0f - ((f4 - f3) / f3)) * 255.0f));
            } else {
                paint.setAlpha(yv7.d4);
            }
            canvas.drawCircle(f5, (M / 2) + i, nm.M(1.2f), paint);
            i2++;
            f2 = f3;
        }
        paint.setAlpha(yv7.d4);
        canvas.drawArc(rectF, u, 360 - (u << 1), true, paint);
        paint.setColor(aje.v0(null, z ? aje.X5 : aje.m8, false));
        canvas.drawCircle(nm.M(4.0f), ((M / 2) + i) - nm.M(2.0f), nm.M(1.0f), paint);
        f();
    }

    @Override // eab
    public final void e() {
        this.g = 0.0f;
        this.e = false;
    }

    public final void f() {
        if (this.e) {
            if (yv7.f(this.c).g()) {
                nm.i3(new hh8(this, (byte) 21), 100L);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            long j = currentTimeMillis - this.d;
            this.d = currentTimeMillis;
            if (j > 50) {
                j = 50;
            }
            float f = this.g;
            if (f >= 1.0f) {
                f = 0.0f;
                this.g = 0.0f;
            }
            float f2 = (j / 300.0f) + f;
            this.g = f2;
            if (f2 > 1.0f) {
                this.g = 1.0f;
            }
            a();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return nm.M(18.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return nm.M(20.0f);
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
