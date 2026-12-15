// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jp8 extends zbb {
    public boolean a = false;
    public final Paint b = new Paint(1);
    public final int c = dlc.t0;
    public long d = 0;
    public boolean e = false;
    public final RectF f = new RectF();
    public float g;
    public final boolean h;
    public final yxb i;

    public jp8(yxb yxbVar, boolean z) {
        this.h = z;
        this.i = yxbVar;
    }

    @Override // zbb
    public final void c(boolean z) {
        this.a = z;
    }

    @Override // zbb
    public final void d() {
        this.d = System.currentTimeMillis();
        this.e = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int M = bm.M(10.0f);
        int M2 = ((bm.M(18.0f) - M) / 2) + getBounds().top;
        if (!this.a) {
            M2 += bm.M(1.0f);
        }
        int i = M2;
        boolean z = this.h;
        int u0 = cyb.u0(z ? cyb.j9 : cyb.ja, this.i);
        Paint paint = this.b;
        paint.setColor(u0);
        RectF rectF = this.f;
        rectF.set(0.0f, i, M, i + M);
        float f = this.g;
        float f2 = 0.5f;
        int e = (int) (f < 0.5f ? ps9.e(f, 0.5f, 1.0f, 35.0f) : ((f - 0.5f) * 35.0f) / 0.5f);
        int i2 = 0;
        while (i2 < 3) {
            float M3 = bm.M(9.2f) + (bm.M(5.0f) * i2);
            float M4 = bm.M(5.0f);
            float f3 = f2;
            float f4 = this.g;
            float f5 = M3 - (M4 * f4);
            if (i2 == 2) {
                paint.setAlpha(Math.min(rv7.d4, (int) ((f4 * 255.0f) / f3)));
            } else if (i2 != 0) {
                paint.setAlpha(rv7.d4);
            } else if (f4 > f3) {
                paint.setAlpha((int) ((1.0f - ((f4 - f3) / f3)) * 255.0f));
            } else {
                paint.setAlpha(rv7.d4);
            }
            canvas.drawCircle(f5, (M / 2) + i, bm.M(1.2f), paint);
            i2++;
            f2 = f3;
        }
        paint.setAlpha(rv7.d4);
        canvas.drawArc(rectF, e, 360 - (e << 1), true, paint);
        paint.setColor(cyb.v0(null, z ? cyb.X5 : cyb.m8, false));
        canvas.drawCircle(bm.M(4.0f), ((M / 2) + i) - bm.M(2.0f), bm.M(1.0f), paint);
        f();
    }

    @Override // zbb
    public final void e() {
        this.g = 0.0f;
        this.e = false;
    }

    public final void f() {
        if (this.e) {
            if (rv7.f(this.c).g()) {
                bm.g3(new gl8(this, (byte) 11), 100L);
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
        return bm.M(18.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return bm.M(20.0f);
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
