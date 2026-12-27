// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lw8 extends mkb {
    public boolean a = false;
    public final Paint b = new Paint(1);
    public final int c = aee.w0;
    public long d = 0;
    public boolean e = false;
    public final RectF f = new RectF();
    public float g;
    public final boolean h;
    public final bqd i;

    public lw8(bqd bqdVar, boolean z) {
        this.h = z;
        this.i = bqdVar;
    }

    @Override // mkb
    public final void c(boolean z) {
        this.a = z;
    }

    @Override // mkb
    public final void d() {
        this.d = System.currentTimeMillis();
        this.e = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int M = an.M(10.0f);
        int M2 = ((an.M(18.0f) - M) / 2) + getBounds().top;
        if (!this.a) {
            M2 += an.M(1.0f);
        }
        int i = M2;
        boolean z = this.h;
        int u0 = fqd.u0(z ? fqd.j9 : fqd.ja, this.i);
        Paint paint = this.b;
        paint.setColor(u0);
        RectF rectF = this.f;
        rectF.set(0.0f, i, M, i + M);
        float f = this.g;
        float f2 = 0.5f;
        int u = (int) (f < 0.5f ? dd9.u(f, 0.5f, 1.0f, 35.0f) : ((f - 0.5f) * 35.0f) / 0.5f);
        int i2 = 0;
        while (i2 < 3) {
            float M3 = an.M(9.2f) + (an.M(5.0f) * i2);
            float M4 = an.M(5.0f);
            float f3 = f2;
            float f4 = this.g;
            float f5 = M3 - (M4 * f4);
            if (i2 == 2) {
                paint.setAlpha(Math.min(q28.d4, (int) ((f4 * 255.0f) / f3)));
            } else if (i2 != 0) {
                paint.setAlpha(q28.d4);
            } else if (f4 > f3) {
                paint.setAlpha((int) ((1.0f - ((f4 - f3) / f3)) * 255.0f));
            } else {
                paint.setAlpha(q28.d4);
            }
            canvas.drawCircle(f5, (M / 2) + i, an.M(1.2f), paint);
            i2++;
            f2 = f3;
        }
        paint.setAlpha(q28.d4);
        canvas.drawArc(rectF, u, 360 - (u << 1), true, paint);
        paint.setColor(fqd.v0(null, z ? fqd.X5 : fqd.m8, false));
        canvas.drawCircle(an.M(4.0f), ((M / 2) + i) - an.M(2.0f), an.M(1.0f), paint);
        f();
    }

    @Override // mkb
    public final void e() {
        this.g = 0.0f;
        this.e = false;
    }

    public final void f() {
        if (this.e) {
            if (q28.f(this.c).g()) {
                an.i3(new vo8(this, (byte) 19), 100L);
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
        return an.M(18.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return an.M(20.0f);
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
