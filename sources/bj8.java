// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.Locale;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class bj8 extends View {
    public int a;
    public boolean b;
    public boolean c;
    public float d;
    public final yg9 e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final TextPaint r;
    private Path s;
    public aj8 w;
    public final xy4 x;

    public bj8(Context context, xy4 xy4Var) {
        super(context);
        this.a = 0;
        this.c = true;
        this.e = new yg9();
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
        this.x = xy4Var;
        paint.setColor(-1711276033);
        paint.setStrokeWidth(bm.M(1.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setColor(-1711276033);
        paint2.setStrokeWidth(bm.M(2.0f));
        paint2.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(bm.M(2.0f));
        paint3.setStyle(style);
        textPaint.setColor(-4210753);
        textPaint.setTextSize(bm.M(13.0f));
    }

    public final void a(int i, MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (i == 1) {
            if (this.a != 0) {
                return;
            }
            yg9 yg9Var = this.e;
            this.a = (int) Math.floor(xr1.y(x, yg9Var.a, yg9Var.c / 5.0f, 1.0f));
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
        xy4 xy4Var = this.x;
        int i2 = xy4Var.a;
        gj8 gj8Var = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? null : (gj8) xy4Var.e : (gj8) xy4Var.d : (gj8) xy4Var.c : (gj8) xy4Var.b;
        int i3 = this.a;
        if (i3 == 1) {
            gj8Var.a = m0c.f(gj8Var.a, min, 100.0f, 0.0f);
        } else if (i3 == 2) {
            gj8Var.b = m0c.f(gj8Var.b, min, 100.0f, 0.0f);
        } else if (i3 == 3) {
            gj8Var.c = m0c.f(gj8Var.c, min, 100.0f, 0.0f);
        } else if (i3 == 4) {
            gj8Var.d = m0c.f(gj8Var.d, min, 100.0f, 0.0f);
        } else if (i3 == 5) {
            gj8Var.e = m0c.f(gj8Var.e, min, 100.0f, 0.0f);
        }
        invalidate();
        aj8 aj8Var = this.w;
        if (aj8Var != null) {
            jj8 jj8Var = ((cj8) aj8Var).a;
            jj8Var.d();
            oj4 oj4Var = jj8Var.m0;
            if (oj4Var != null) {
                oj4Var.b(false, false, false);
            }
        }
        this.d = y;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        gj8 gj8Var;
        yg9 yg9Var = this.e;
        float f2 = yg9Var.c / 5.0f;
        int i = 0;
        int i2 = 0;
        while (true) {
            f = yg9Var.a;
            if (i2 >= 4) {
                break;
            }
            float f3 = f + f2 + (i2 * f2);
            float f4 = yg9Var.b;
            canvas.drawLine(f3, f4, f3, f4 + yg9Var.d, this.f);
            i2++;
        }
        float f5 = yg9Var.b;
        canvas.drawLine(f, f5 + yg9Var.d, f + yg9Var.c, f5, this.h);
        xy4 xy4Var = this.x;
        int i3 = xy4Var.a;
        int i4 = 3;
        Paint paint = this.n;
        if (i3 == 0) {
            paint.setColor(-1);
            gj8Var = (gj8) xy4Var.b;
        } else if (i3 == 1) {
            paint.setColor(-1229492);
            gj8Var = (gj8) xy4Var.c;
        } else if (i3 == 2) {
            paint.setColor(-15667555);
            gj8Var = (gj8) xy4Var.d;
        } else if (i3 != 3) {
            gj8Var = null;
        } else {
            paint.setColor(-13404165);
            gj8Var = (gj8) xy4Var.e;
        }
        int i5 = 0;
        while (i5 < 5) {
            String format = i5 != 0 ? i5 != 1 ? i5 != 2 ? i5 != i4 ? i5 != 4 ? "" : String.format(Locale.US, "%.2f", Float.valueOf(gj8Var.e / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(gj8Var.d / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(gj8Var.c / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(gj8Var.b / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(gj8Var.a / 100.0f));
            TextPaint textPaint = this.r;
            canvas.drawText(format, (i5 * f2) + xr1.y(f2, textPaint.measureText(format), 2.0f, yg9Var.a), (yg9Var.b + yg9Var.d) - bm.M(4.0f), textPaint);
            i5++;
            i4 = 3;
        }
        float[] a = gj8Var.a();
        invalidate();
        this.s.reset();
        while (true) {
            int length = a.length / 2;
            Path path = this.s;
            if (i >= length) {
                canvas.drawPath(path, paint);
                return;
            }
            float f6 = yg9Var.a;
            int i6 = i << 1;
            if (i == 0) {
                path.moveTo((a[i6] * yg9Var.c) + f6, ((1.0f - a[i6 + 1]) * yg9Var.d) + yg9Var.b);
            } else {
                path.lineTo((a[i6] * yg9Var.c) + f6, ((1.0f - a[i6 + 1]) * yg9Var.d) + yg9Var.b);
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
                yg9 yg9Var = this.e;
                float f = yg9Var.a;
                if (x >= f && x <= f + yg9Var.c) {
                    float f2 = yg9Var.b;
                    if (y >= f2 && y <= f2 + yg9Var.d) {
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

    public void setDelegate(aj8 aj8Var) {
        this.w = aj8Var;
    }
}
