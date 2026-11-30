// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ri8 extends r4b {
    public boolean a = false;
    public final Paint b = new Paint(1);
    public final int c = pdc.t0;
    public long d = 0;
    public boolean e = false;
    public final RectF f = new RectF();
    public float g;
    public final boolean h;
    public final kqb i;

    public ri8(kqb kqbVar, boolean z) {
        this.h = z;
        this.i = kqbVar;
    }

    @Override // r4b
    public final void c(boolean z) {
        this.a = z;
    }

    @Override // r4b
    public final void d() {
        this.d = System.currentTimeMillis();
        this.e = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int M = gl.M(10.0f);
        int M2 = ((gl.M(18.0f) - M) / 2) + getBounds().top;
        if (!this.a) {
            M2 += gl.M(1.0f);
        }
        int i = M2;
        boolean z = this.h;
        int v0 = pqb.v0(z ? pqb.p9 : pqb.pa, this.i);
        Paint paint = this.b;
        paint.setColor(v0);
        RectF rectF = this.f;
        rectF.set(0.0f, i, M, i + M);
        float f = this.g;
        float f2 = 0.5f;
        int e = (int) (f < 0.5f ? ck9.e(f, 0.5f, 1.0f, 35.0f) : ((f - 0.5f) * 35.0f) / 0.5f);
        int i2 = 0;
        while (i2 < 3) {
            float M3 = gl.M(9.2f) + (gl.M(5.0f) * i2);
            float M4 = gl.M(5.0f);
            float f3 = f2;
            float f4 = this.g;
            float f5 = M3 - (M4 * f4);
            if (i2 == 2) {
                paint.setAlpha(Math.min(ep7.d4, (int) ((f4 * 255.0f) / f3)));
            } else if (i2 != 0) {
                paint.setAlpha(ep7.d4);
            } else if (f4 > f3) {
                paint.setAlpha((int) ((1.0f - ((f4 - f3) / f3)) * 255.0f));
            } else {
                paint.setAlpha(ep7.d4);
            }
            canvas.drawCircle(f5, (M / 2) + i, gl.M(1.2f), paint);
            i2++;
            f2 = f3;
        }
        paint.setAlpha(ep7.d4);
        canvas.drawArc(rectF, e, 360 - (e << 1), true, paint);
        paint.setColor(pqb.w0(null, z ? pqb.d6 : pqb.s8, false));
        canvas.drawCircle(gl.M(4.0f), ((M / 2) + i) - gl.M(2.0f), gl.M(1.0f), paint);
        f();
    }

    @Override // r4b
    public final void e() {
        this.g = 0.0f;
        this.e = false;
    }

    public final void f() {
        if (this.e) {
            if (ep7.f(this.c).g()) {
                gl.e3(new h58(this, (byte) 28), 100L);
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
        return gl.M(18.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return gl.M(20.0f);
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
