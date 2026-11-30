// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.Locale;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ac8 extends View {
    public int a;
    public boolean b;
    public boolean c;
    public float d;
    public final o99 e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final TextPaint r;
    private Path s;
    public zb8 w;
    public final sv4 x;

    public ac8(Context context, sv4 sv4Var) {
        super(context);
        this.a = 0;
        this.c = true;
        this.e = new o99();
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        Paint paint3 = new Paint(1);
        this.n = paint3;
        TextPaint textPaint = new TextPaint(1);
        this.r = textPaint;
        this.s = new Path();
        setWillNotDraw(false);
        this.x = sv4Var;
        paint.setColor(-1711276033);
        paint.setStrokeWidth(hl.M(1.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setColor(-1711276033);
        paint2.setStrokeWidth(hl.M(2.0f));
        paint2.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(hl.M(2.0f));
        paint3.setStyle(style);
        textPaint.setColor(-4210753);
        textPaint.setTextSize(hl.M(13.0f));
    }

    public final void a(int i, MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (i == 1) {
            if (this.a != 0) {
                return;
            }
            o99 o99Var = this.e;
            this.a = (int) Math.floor(dp1.z(x, o99Var.a, o99Var.c / 5.0f, 1.0f));
            return;
        }
        if (i != 2) {
            if ((i == 3 || i == 4 || i == 5) && this.a != 0) {
                this.a = 0;
                return;
            }
            return;
        }
        float min = Math.min(2.0f, (this.d - y) / 8.0f);
        sv4 sv4Var = this.x;
        int i2 = sv4Var.a;
        fc8 fc8Var = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? null : (fc8) sv4Var.e : (fc8) sv4Var.d : (fc8) sv4Var.c : (fc8) sv4Var.b;
        int i3 = this.a;
        if (i3 == 1) {
            fc8Var.a = irb.f(fc8Var.a, min, 100.0f, 0.0f);
        } else if (i3 == 2) {
            fc8Var.b = irb.f(fc8Var.b, min, 100.0f, 0.0f);
        } else if (i3 == 3) {
            fc8Var.c = irb.f(fc8Var.c, min, 100.0f, 0.0f);
        } else if (i3 == 4) {
            fc8Var.d = irb.f(fc8Var.d, min, 100.0f, 0.0f);
        } else if (i3 == 5) {
            fc8Var.e = irb.f(fc8Var.e, min, 100.0f, 0.0f);
        }
        invalidate();
        zb8 zb8Var = this.w;
        if (zb8Var != null) {
            hc8 hc8Var = ((bc8) zb8Var).a;
            hc8Var.e();
            ug4 ug4Var = hc8Var.m0;
            if (ug4Var != null) {
                ug4Var.b(false, false, false);
            }
        }
        this.d = y;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        fc8 fc8Var;
        o99 o99Var = this.e;
        float f2 = o99Var.c / 5.0f;
        int i = 0;
        int i2 = 0;
        while (true) {
            f = o99Var.a;
            if (i2 >= 4) {
                break;
            }
            float f3 = f + f2 + (i2 * f2);
            float f4 = o99Var.b;
            canvas.drawLine(f3, f4, f3, f4 + o99Var.d, this.f);
            i2++;
        }
        float f5 = o99Var.b;
        canvas.drawLine(f, f5 + o99Var.d, f + o99Var.c, f5, this.h);
        sv4 sv4Var = this.x;
        int i3 = sv4Var.a;
        int i4 = 3;
        Paint paint = this.n;
        if (i3 == 0) {
            paint.setColor(-1);
            fc8Var = (fc8) sv4Var.b;
        } else if (i3 == 1) {
            paint.setColor(-1229492);
            fc8Var = (fc8) sv4Var.c;
        } else if (i3 == 2) {
            paint.setColor(-15667555);
            fc8Var = (fc8) sv4Var.d;
        } else if (i3 != 3) {
            fc8Var = null;
        } else {
            paint.setColor(-13404165);
            fc8Var = (fc8) sv4Var.e;
        }
        int i5 = 0;
        while (i5 < 5) {
            String format = i5 != 0 ? i5 != 1 ? i5 != 2 ? i5 != i4 ? i5 != 4 ? "" : String.format(Locale.US, "%.2f", Float.valueOf(fc8Var.e / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(fc8Var.d / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(fc8Var.c / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(fc8Var.b / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(fc8Var.a / 100.0f));
            TextPaint textPaint = this.r;
            canvas.drawText(format, (i5 * f2) + dp1.z(f2, textPaint.measureText(format), 2.0f, o99Var.a), (o99Var.b + o99Var.d) - hl.M(4.0f), textPaint);
            i5++;
            i4 = 3;
        }
        float[] a = fc8Var.a();
        invalidate();
        this.s.reset();
        while (true) {
            int length = a.length / 2;
            Path path = this.s;
            if (i >= length) {
                canvas.drawPath(path, paint);
                return;
            }
            float f6 = o99Var.a;
            int i6 = i << 1;
            if (i == 0) {
                path.moveTo((a[i6] * o99Var.c) + f6, ((1.0f - a[i6 + 1]) * o99Var.d) + o99Var.b);
            } else {
                path.lineTo((a[i6] * o99Var.c) + f6, ((1.0f - a[i6 + 1]) * o99Var.d) + o99Var.b);
            }
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0014, code lost:
    
        if (r0 != 6) goto L44;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                        }
                    }
                } else if (this.b) {
                    a(2, motionEvent);
                    return true;
                }
                return true;
            }
            if (this.b) {
                a(3, motionEvent);
                this.b = false;
            }
            this.c = true;
            return true;
        }
        if (motionEvent.getPointerCount() == 1) {
            if (this.c && !this.b) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                this.d = y;
                o99 o99Var = this.e;
                float f = o99Var.a;
                if (x >= f && x <= f + o99Var.c) {
                    float f2 = o99Var.b;
                    if (y >= f2 && y <= f2 + o99Var.d) {
                        this.b = true;
                    }
                }
                this.c = false;
                if (this.b) {
                    a(1, motionEvent);
                    return true;
                }
            }
        } else if (this.b) {
            a(3, motionEvent);
            this.c = true;
            this.b = false;
        }
        return true;
    }

    public void setDelegate(zb8 zb8Var) {
        this.w = zb8Var;
    }
}
