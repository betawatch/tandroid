// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bj8 extends x4b {
    public boolean a = false;
    public final Paint b = new Paint(1);
    public final int c = aec.t0;
    public long d = 0;
    public boolean e = false;
    public final RectF f = new RectF();
    public float g;
    public final boolean h;
    public final wqb i;

    public bj8(wqb wqbVar, boolean z) {
        this.h = z;
        this.i = wqbVar;
    }

    @Override // x4b
    public final void c(boolean z) {
        this.a = z;
    }

    @Override // x4b
    public final void d() {
        this.d = System.currentTimeMillis();
        this.e = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int L = hm.L(10.0f);
        int L2 = ((hm.L(18.0f) - L) / 2) + getBounds().top;
        if (!this.a) {
            L2 += hm.L(1.0f);
        }
        int i = L2;
        boolean z = this.h;
        int v0 = brb.v0(z ? brb.p9 : brb.pa, this.i);
        Paint paint = this.b;
        paint.setColor(v0);
        RectF rectF = this.f;
        rectF.set(0.0f, i, L, i + L);
        float f = this.g;
        float f2 = 0.5f;
        int e = (int) (f < 0.5f ? mk9.e(f, 0.5f, 1.0f, 35.0f) : ((f - 0.5f) * 35.0f) / 0.5f);
        int i2 = 0;
        while (i2 < 3) {
            float L3 = hm.L(9.2f) + (hm.L(5.0f) * i2);
            float L4 = hm.L(5.0f);
            float f3 = f2;
            float f4 = this.g;
            float f5 = L3 - (L4 * f4);
            if (i2 == 2) {
                paint.setAlpha(Math.min(op7.d4, (int) ((f4 * 255.0f) / f3)));
            } else if (i2 != 0) {
                paint.setAlpha(op7.d4);
            } else if (f4 > f3) {
                paint.setAlpha((int) ((1.0f - ((f4 - f3) / f3)) * 255.0f));
            } else {
                paint.setAlpha(op7.d4);
            }
            canvas.drawCircle(f5, (L / 2) + i, hm.L(1.2f), paint);
            i2++;
            f2 = f3;
        }
        paint.setAlpha(op7.d4);
        canvas.drawArc(rectF, e, 360 - (e << 1), true, paint);
        paint.setColor(brb.w0(null, z ? brb.d6 : brb.s8, false));
        canvas.drawCircle(hm.L(4.0f), ((L / 2) + i) - hm.L(2.0f), hm.L(1.0f), paint);
        f();
    }

    @Override // x4b
    public final void e() {
        this.g = 0.0f;
        this.e = false;
    }

    public final void f() {
        if (this.e) {
            if (op7.f(this.c).g()) {
                hm.d3(new aj8(this, (byte) 0), 100L);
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
        return hm.L(18.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return hm.L(20.0f);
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
