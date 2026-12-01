// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.view.animation.DecelerateInterpolator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class fdc extends d7b {
    public final int a = dgc.t0;
    public boolean b = false;
    public final float[] c = new float[3];
    public final float[] d = {0.0f, 150.0f, 300.0f};
    public final float[] e = {0.0f, 0.0f, 0.0f};
    public long f = 0;
    public boolean g = false;
    public final DecelerateInterpolator h = new DecelerateInterpolator();
    public boolean i;
    public final Paint j;

    public fdc(boolean z) {
        if (z) {
            this.j = new Paint(1);
        }
    }

    @Override // d7b
    public final void b(int i) {
        Paint paint = this.j;
        if (paint != null) {
            paint.setColor(i);
        }
    }

    @Override // d7b
    public final void c(boolean z) {
        this.b = z;
    }

    @Override // d7b
    public final void d() {
        this.f = System.currentTimeMillis();
        this.g = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int M;
        int i;
        int i2 = getBounds().left;
        if (this.b) {
            M = gl.M(8.5f);
            i = getBounds().top;
        } else {
            M = gl.M(9.3f);
            i = getBounds().top;
        }
        int i3 = M + i;
        Paint paint = this.j;
        if (paint == null) {
            paint = etb.c2;
            paint.setAlpha(or7.d4);
        }
        float M2 = gl.M(3.0f) + i2;
        float f = i3;
        float[] fArr = this.c;
        canvas.drawCircle(M2, f, fArr[0] * gl.p, paint);
        canvas.drawCircle(gl.M(9.0f) + i2, f, fArr[1] * gl.p, paint);
        canvas.drawCircle(gl.M(15.0f) + i2, f, fArr[2] * gl.p, paint);
        f();
    }

    @Override // d7b
    public final void e() {
        for (int i = 0; i < 3; i++) {
            this.e[i] = 0.0f;
            this.c[i] = 1.33f;
        }
        float[] fArr = this.d;
        fArr[0] = 0.0f;
        fArr[1] = 150.0f;
        fArr[2] = 300.0f;
        this.g = false;
    }

    public final void f() {
        if (this.g) {
            if (or7.f(this.a).g() && !this.i) {
                gl.e3(new hxb(this, (byte) 13), 100L);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            long j = currentTimeMillis - this.f;
            this.f = currentTimeMillis;
            if (j > 50) {
                j = 50;
            }
            for (int i = 0; i < 3; i++) {
                float[] fArr = this.e;
                float f = fArr[i] + j;
                fArr[i] = f;
                float[] fArr2 = this.d;
                float f2 = f - fArr2[i];
                float[] fArr3 = this.c;
                if (f2 > 0.0f) {
                    DecelerateInterpolator decelerateInterpolator = this.h;
                    if (f2 <= 320.0f) {
                        fArr3[i] = decelerateInterpolator.getInterpolation(f2 / 320.0f) + 1.33f;
                    } else if (f2 <= 640.0f) {
                        fArr3[i] = (1.0f - decelerateInterpolator.getInterpolation((f2 - 320.0f) / 320.0f)) + 1.33f;
                    } else if (f2 >= 800.0f) {
                        fArr[i] = 0.0f;
                        fArr2[i] = 0.0f;
                        fArr3[i] = 1.33f;
                    } else {
                        fArr3[i] = 1.33f;
                    }
                } else {
                    fArr3[i] = 1.33f;
                }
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
        return gl.M(18.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Paint paint = this.j;
        if (paint != null) {
            paint.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }
}
