// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qh2 extends x5b {
    public final /* synthetic */ byte a;
    public boolean b;
    public long c;
    public boolean d;
    public float e;
    public int f;
    public final Paint g;
    public final Object h;

    public qh2(boolean z) {
        this.a = (byte) 1;
        this.b = false;
        this.c = 0L;
        this.d = false;
        this.h = new RectF();
        this.f = lq7.d4;
        if (z) {
            Paint paint = new Paint(1);
            this.g = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(hl.M(2.0f));
        }
    }

    @Override // x5b
    public final void b(int i) {
        byte b = this.a;
        Paint paint = this.g;
        switch (b) {
            case 0:
                if (this.f != i) {
                    ((Paint) this.h).setColor(i);
                    paint.setColor(i);
                }
                this.f = i;
                break;
            default:
                if (paint != null) {
                    paint.setColor(i);
                    break;
                }
                break;
        }
    }

    @Override // x5b
    public final void c(boolean z) {
        switch (this.a) {
            case 0:
                break;
            default:
                this.b = z;
                break;
        }
    }

    @Override // x5b
    public final void d() {
        switch (this.a) {
            case 0:
                this.c = System.currentTimeMillis();
                this.b = true;
                invalidateSelf();
                break;
            default:
                this.c = System.currentTimeMillis();
                this.d = true;
                invalidateSelf();
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float M;
        float O;
        byte b = this.a;
        Paint paint = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                float min = Math.min(this.e, 1.0f);
                float interpolation = v43.i.getInterpolation(min < 0.3f ? min / 0.3f : 1.0f);
                v43 v43Var = v43.g;
                float interpolation2 = v43Var.getInterpolation(min < 0.3f ? 0.0f : (min - 0.3f) / 0.7f);
                if (this.d) {
                    M = se4.A(1.0f, interpolation, hl.M(7.0f) - hl.M(2.1f), hl.M(2.1f) * interpolation);
                    O = (1.0f - v43Var.getInterpolation(this.e / 2.0f)) * hl.O(1.5f);
                } else {
                    M = ((hl.M(7.0f) - hl.M(2.1f)) * interpolation) + ((1.0f - interpolation) * hl.M(2.1f));
                    O = hl.O(1.5f) * v43.h.getInterpolation(this.e / 2.0f);
                }
                float M2 = hl.M(11.0f) / 2.0f;
                float O2 = hl.O(2.0f);
                float O3 = (hl.O(0.5f) * interpolation) - (hl.O(0.5f) * interpolation2);
                if (paint == null) {
                    paint = xrb.d2;
                }
                Paint paint2 = (Paint) obj;
                if (paint2 == null) {
                    paint2 = xrb.c2;
                }
                if (paint.getStrokeWidth() != hl.M(0.8f)) {
                    paint.setStrokeWidth(hl.M(0.8f));
                }
                int i = 0;
                for (int i2 = 2; i < i2; i2 = 2) {
                    canvas.save();
                    canvas.translate(hl.O(0.2f) + (paint.getStrokeWidth() / 2.0f) + O + (hl.M(9.0f) * i) + getBounds().left, hl.O(2.0f) + (paint.getStrokeWidth() / 2.0f) + getBounds().top);
                    RectF rectF = hl.P;
                    rectF.set(0.0f, O3, hl.M(7.0f), hl.M(11.0f) - O3);
                    canvas.drawOval(rectF, paint);
                    canvas.drawCircle(M, M2, O2, paint2);
                    canvas.restore();
                    i++;
                }
                if (this.b) {
                    long currentTimeMillis = System.currentTimeMillis();
                    long j = currentTimeMillis - this.c;
                    this.c = currentTimeMillis;
                    float f = ((j > 50 ? 50L : j) / 500.0f) + this.e;
                    this.e = f;
                    if (f >= 2.0f) {
                        this.e = 0.0f;
                        this.d = !this.d;
                    }
                    a();
                    break;
                }
                break;
            default:
                RectF rectF2 = (RectF) obj;
                if (paint == null) {
                    paint = xrb.d2;
                }
                if (paint.getStrokeWidth() != hl.M(2.0f)) {
                    paint.setStrokeWidth(hl.M(2.0f));
                }
                canvas.save();
                canvas.translate(0.0f, hl.M(this.b ? 1.0f : 2.0f) + (hl.M(14.0f) / 2));
                for (int i3 = 0; i3 < 4; i3++) {
                    int i4 = this.f;
                    if (i3 == 0) {
                        paint.setAlpha((int) (i4 * this.e));
                    } else if (i3 == 3) {
                        paint.setAlpha((int) ((1.0f - this.e) * i4));
                    } else {
                        paint.setAlpha(i4);
                    }
                    float M3 = (hl.M(4.0f) * this.e) + (hl.M(4.0f) * i3);
                    float f2 = -M3;
                    rectF2.set(f2, f2, M3, M3);
                    canvas.drawArc(rectF2, -15.0f, 30.0f, false, paint);
                }
                canvas.restore();
                if (this.d) {
                    long currentTimeMillis2 = System.currentTimeMillis();
                    long j2 = currentTimeMillis2 - this.c;
                    this.c = currentTimeMillis2;
                    this.e = ((j2 <= 50 ? j2 : 50L) / 800.0f) + this.e;
                    while (true) {
                        float f3 = this.e;
                        if (f3 <= 1.0f) {
                            a();
                            break;
                        } else {
                            this.e = f3 - 1.0f;
                        }
                    }
                }
                break;
        }
    }

    @Override // x5b
    public final void e() {
        switch (this.a) {
            case 0:
                this.b = false;
                break;
            default:
                this.d = false;
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        switch (this.a) {
            case 0:
                return hl.M(18.0f);
            default:
                return hl.M(14.0f);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        switch (this.a) {
            case 0:
                return hl.M(20.0f);
            default:
                return hl.M(18.0f);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        byte b = this.a;
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                this.f = i;
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        byte b = this.a;
    }

    private final void f(int i) {
    }

    private final void g(ColorFilter colorFilter) {
    }

    private final void h(ColorFilter colorFilter) {
    }

    private final void i(boolean z) {
    }

    public qh2() {
        this.a = (byte) 0;
        this.c = 0L;
        this.b = false;
        this.d = true;
        Paint paint = new Paint(1);
        this.g = paint;
        this.h = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hl.O(1.2f));
    }
}
