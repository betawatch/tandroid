// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.view.animation.DecelerateInterpolator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class pfc extends j9b {
    public final int a = nic.t0;
    public boolean b = false;
    public final float[] c = new float[3];
    public final float[] d = {0.0f, 150.0f, 300.0f};
    public final float[] e = {0.0f, 0.0f, 0.0f};
    public long f = 0;
    public boolean g = false;
    public final DecelerateInterpolator h = new DecelerateInterpolator();
    public boolean i;
    public final Paint j;

    public pfc(boolean z) {
        if (z) {
            this.j = new Paint(1);
        }
    }

    @Override // j9b
    public final void b(int i) {
        Paint paint = this.j;
        if (paint != null) {
            paint.setColor(i);
        }
    }

    @Override // j9b
    public final void c(boolean z) {
        this.b = z;
    }

    @Override // j9b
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
            M = pl.M(8.5f);
            i = getBounds().top;
        } else {
            M = pl.M(9.3f);
            i = getBounds().top;
        }
        int i3 = M + i;
        Paint paint = this.j;
        if (paint == null) {
            paint = lvb.c2;
            paint.setAlpha(rt7.d4);
        }
        float M2 = pl.M(3.0f) + i2;
        float f = i3;
        float[] fArr = this.c;
        canvas.drawCircle(M2, f, fArr[0] * pl.p, paint);
        canvas.drawCircle(pl.M(9.0f) + i2, f, fArr[1] * pl.p, paint);
        canvas.drawCircle(pl.M(15.0f) + i2, f, fArr[2] * pl.p, paint);
        f();
    }

    @Override // j9b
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
            if (rt7.f(this.a).g() && !this.i) {
                pl.f3(new pub(this, (byte) 17), 100L);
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
        return pl.M(18.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return pl.M(18.0f);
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
