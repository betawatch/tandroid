// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ji2 extends d7b {
    public final /* synthetic */ byte a;
    public boolean b;
    public long c;
    public boolean d;
    public float e;
    public int f;
    public final Paint g;
    public final Object h;

    public ji2(boolean z) {
        this.a = (byte) 1;
        this.b = false;
        this.c = 0L;
        this.d = false;
        this.h = new RectF();
        this.f = or7.d4;
        if (z) {
            Paint paint = new Paint(1);
            this.g = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(gl.M(2.0f));
        }
    }

    @Override // d7b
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

    @Override // d7b
    public final void c(boolean z) {
        switch (this.a) {
            case 0:
                break;
            default:
                this.b = z;
                break;
        }
    }

    @Override // d7b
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
                float interpolation = q53.i.getInterpolation(min < 0.3f ? min / 0.3f : 1.0f);
                q53 q53Var = q53.g;
                float interpolation2 = q53Var.getInterpolation(min < 0.3f ? 0.0f : (min - 0.3f) / 0.7f);
                if (this.d) {
                    M = nf4.A(1.0f, interpolation, gl.M(7.0f) - gl.M(2.1f), gl.M(2.1f) * interpolation);
                    O = (1.0f - q53Var.getInterpolation(this.e / 2.0f)) * gl.O(1.5f);
                } else {
                    M = ((gl.M(7.0f) - gl.M(2.1f)) * interpolation) + ((1.0f - interpolation) * gl.M(2.1f));
                    O = gl.O(1.5f) * q53.h.getInterpolation(this.e / 2.0f);
                }
                float M2 = gl.M(11.0f) / 2.0f;
                float O2 = gl.O(2.0f);
                float O3 = (gl.O(0.5f) * interpolation) - (gl.O(0.5f) * interpolation2);
                if (paint == null) {
                    paint = etb.d2;
                }
                Paint paint2 = (Paint) obj;
                if (paint2 == null) {
                    paint2 = etb.c2;
                }
                if (paint.getStrokeWidth() != gl.M(0.8f)) {
                    paint.setStrokeWidth(gl.M(0.8f));
                }
                int i = 0;
                for (int i2 = 2; i < i2; i2 = 2) {
                    canvas.save();
                    canvas.translate(gl.O(0.2f) + (paint.getStrokeWidth() / 2.0f) + O + (gl.M(9.0f) * i) + getBounds().left, gl.O(2.0f) + (paint.getStrokeWidth() / 2.0f) + getBounds().top);
                    RectF rectF = gl.P;
                    rectF.set(0.0f, O3, gl.M(7.0f), gl.M(11.0f) - O3);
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
                    paint = etb.d2;
                }
                if (paint.getStrokeWidth() != gl.M(2.0f)) {
                    paint.setStrokeWidth(gl.M(2.0f));
                }
                canvas.save();
                canvas.translate(0.0f, gl.M(this.b ? 1.0f : 2.0f) + (gl.M(14.0f) / 2));
                for (int i3 = 0; i3 < 4; i3++) {
                    int i4 = this.f;
                    if (i3 == 0) {
                        paint.setAlpha((int) (i4 * this.e));
                    } else if (i3 == 3) {
                        paint.setAlpha((int) ((1.0f - this.e) * i4));
                    } else {
                        paint.setAlpha(i4);
                    }
                    float M3 = (gl.M(4.0f) * this.e) + (gl.M(4.0f) * i3);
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

    @Override // d7b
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
                return gl.M(18.0f);
            default:
                return gl.M(14.0f);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        switch (this.a) {
            case 0:
                return gl.M(20.0f);
            default:
                return gl.M(18.0f);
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

    public ji2() {
        this.a = (byte) 0;
        this.c = 0L;
        this.b = false;
        this.d = true;
        Paint paint = new Paint(1);
        this.g = paint;
        this.h = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.O(1.2f));
    }
}
