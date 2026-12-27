// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bea extends Drawable {
    public final Paint b;
    public boolean f;
    public byte j;
    public boolean m;
    public z47 o;
    public float p;
    public float q;
    public float r;
    public int a = e38.d4;
    private Path c = new Path();
    public final RectF d = new RectF();
    public long e = -1;
    public float g = 0.0f;
    public float h = 0.0f;
    public final float[] i = new float[2];
    public byte k = 0;
    public boolean l = false;
    public final go n = new go(1.0f, new ay9(this, 19), 0, 350, d93.h);

    public bea() {
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(an.M(1.333f));
    }

    public final void a(int i) {
        Paint paint = this.b;
        paint.setColor(i);
        this.a = paint.getAlpha();
        paint.setAlpha(e38.d4);
    }

    public final void b(int i) {
        c(i, true, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i, boolean z, boolean z2) {
        if (this.k == i) {
            if (i != 2) {
                an.r(this.o);
                this.o = null;
                return;
            }
            return;
        }
        if (!z2 && i == 2) {
            if (this.o == null) {
                z47 z47Var = new z47(this, i, z);
                this.o = z47Var;
                an.i3(z47Var, 65L);
                return;
            }
            return;
        }
        z47 z47Var2 = this.o;
        if (z47Var2 != null) {
            an.r(z47Var2);
        }
        go goVar = this.n;
        boolean z3 = false;
        if (goVar.c < 1.0f && z) {
            c(this.k, false, false);
        }
        if (i == 2) {
            this.g = 180.0f;
            this.e = -1L;
        } else if (this.k == 2) {
            if (i == 0) {
                this.h = -45.0f;
            } else {
                this.h = 0.0f;
            }
        }
        if (z) {
            byte b = this.k;
            this.j = b;
            this.k = i;
            if (b == 2 && i != 2) {
                z3 = true;
            }
            this.l = z3;
            goVar.f(true, 0.0f);
        } else {
            this.k = i;
            this.j = i;
            this.l = false;
            goVar.f(true, 1.0f);
        }
        invalidateSelf();
    }

    public final float d(float f) {
        return de9.d(0.5f, f, this.p, this.q);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v2 */
    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        ?? r19;
        float f;
        ?? r23;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z;
        Rect bounds = getBounds();
        this.p = Math.min(bounds.width(), bounds.height());
        this.q = bounds.centerX();
        this.r = bounds.centerY();
        int i = this.a;
        if (i < 255) {
            float f6 = bounds.left;
            float f7 = bounds.top;
            float f8 = bounds.right;
            float f9 = bounds.bottom;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(f6, f7, f8, f9, i, 31);
        } else {
            canvas2 = canvas;
        }
        float f10 = this.n.f(false, this.l ? 0.0f : 1.0f);
        byte b = this.k;
        byte b2 = this.j;
        float f11 = b == 0 ? b2 == 0 ? 1.0f : f10 : b2 == 0 ? 1.0f - f10 : 0.0f;
        float f12 = b == 1 ? b2 == 1 ? 1.0f : f10 : b2 == 1 ? 1.0f - f10 : 0.0f;
        float f13 = b == 2 ? b2 == 2 ? 1.0f : f10 : b2 == 2 ? 1.0f - f10 : 0.0f;
        Paint paint = this.b;
        if (f11 > 0.0f) {
            boolean z2 = true;
            float V1 = an.V1(d(0.25f), d(0.444f), f11);
            float V12 = an.V1(e(0.5f), e(0.444f), f11);
            float V13 = an.V1(0.0f, this.p * 0.208f, f11);
            r19 = z2;
            if (V13 >= this.p * 0.075f) {
                canvas2.drawCircle(V1, V12, V13, paint);
                r19 = z2;
            }
        } else {
            r19 = 1;
        }
        if (f11 > 0.0f || f12 > 0.0f) {
            canvas2.save();
            f = 45.0f;
            canvas2.rotate(f11 * 45.0f, this.q, this.r);
            float d = ((this.j == 2 ? d(0.75f) : d(0.2409f)) * f13) + (d(0.7638f) * f12) + (d(0.914f) * f11);
            float e = e(0.5f);
            r23 = 0;
            float d2 = ((this.j == 2 ? d(0.75f) : d(0.2409f)) * f13) + (d(0.2409f) * f12) + (d(0.658f) * f11);
            float e2 = e(0.5f);
            if (w0h.a(d, e, d2, e2) <= this.p * 0.075f) {
                f2 = f13;
                f3 = 0.0f;
                f4 = 0.5f;
                f5 = 0.25f;
            } else {
                f2 = f13;
                f3 = 0.0f;
                f4 = 0.5f;
                f5 = 0.25f;
                canvas2.drawLine(d, e, d2, e2, paint);
            }
            canvas2.restore();
        } else {
            f = 45.0f;
            f3 = 0.0f;
            r23 = 0;
            f5 = 0.25f;
            f2 = f13;
            f4 = 0.5f;
        }
        if (f12 > f3) {
            float V14 = this.j == 2 ? an.V1(d(0.75f), d(0.2409f), f12) : d(0.2409f);
            canvas2.save();
            canvas2.rotate(f11 * f, this.q, this.r);
            float d3 = (d(0.2452f) * f12) + V14;
            float V15 = an.V1(e(f4), e(f5), f12);
            float e3 = e(f4);
            float d4 = (d(0.2452f) * f12) + V14;
            float V16 = an.V1(e(f4), e(0.75f), f12);
            if (Math.max(w0h.a(d3, V15, V14, e3), w0h.a(d4, V16, V14, e3)) > this.p * 0.075f) {
                this.c.rewind();
                this.c.moveTo(d3, V15);
                this.c.lineTo(V14, e3);
                this.c.lineTo(d4, V16);
                canvas2.drawPath(this.c, paint);
            }
            canvas2.restore();
        }
        if (f2 > f3) {
            long j = this.e;
            if (j < 0 && f2 > 0.8f) {
                j = System.currentTimeMillis();
                this.e = j;
                this.m = this.l;
            }
            if (j > 0) {
                float[] fArr = this.i;
                lm2.a((System.currentTimeMillis() - this.e) % 5400.0f, fArr);
                float f14 = fArr[r23];
                float f15 = fArr[r19];
                if (this.k != 2 && !this.l) {
                    float max = Math.max(f3, (((float) Math.floor((f14 - 180.0f) / 360.0f)) * 360.0f) + 180.0f);
                    f15 = Math.min(f15, this.h + max);
                    f14 = an.V1(f15, Math.min(f14, max + this.h), f2);
                }
                float f16 = this.h;
                float f17 = this.g;
                float f18 = f17 + f14;
                float f19 = f17 + f15;
                float f20 = f18 % 360.0f;
                if (f20 < 0.0f) {
                    f20 += 360.0f;
                }
                float f21 = f19 % 360.0f;
                if (f21 < 0.0f) {
                    f21 += 360.0f;
                }
                boolean z3 = (f20 <= f21 ? f16 < f20 || f16 > f21 : f16 < f20 && f16 > f21) ? r23 : r19;
                boolean z4 = this.l;
                if (z4 && !this.m) {
                    this.m = z4;
                    this.f = z3;
                }
                boolean z5 = this.f;
                if (!z5 || z3) {
                    z = r23;
                } else {
                    z = r23;
                    this.f = z;
                    z5 = z;
                }
                if (z4 && z3 && !z5) {
                    this.l = z;
                }
                float d5 = d(f5);
                float e4 = e(f5);
                float d6 = d(0.75f);
                float e5 = e(0.75f);
                float f22 = f14;
                RectF rectF = this.d;
                rectF.set(d5, e4, d6, e5);
                canvas2.drawArc(rectF, this.g + f22, f15 - f22, false, paint);
                invalidateSelf();
            }
        }
        if (this.a < 255) {
            canvas.restore();
        }
        if (f10 < 1.0f) {
            invalidateSelf();
        }
    }

    public final float e(float f) {
        return de9.d(0.5f, f, this.p, this.r);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return an.M(24.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return an.M(24.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a = i;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.b.setColorFilter(colorFilter);
    }
}
