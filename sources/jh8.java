// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.Locale;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jh8 extends View {
    public int a;
    public boolean b;
    public boolean c;
    public float d;
    public final af9 e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final TextPaint r;
    private Path s;
    public ih8 w;
    public final qy4 x;

    public jh8(Context context, qy4 qy4Var) {
        super(context);
        this.a = 0;
        this.c = true;
        this.e = new af9();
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
        this.x = qy4Var;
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
            af9 af9Var = this.e;
            this.a = (int) Math.floor(ds1.y(x, af9Var.a, af9Var.c / 5.0f, 1.0f));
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
        qy4 qy4Var = this.x;
        int i2 = qy4Var.a;
        oh8 oh8Var = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? null : (oh8) qy4Var.e : (oh8) qy4Var.d : (oh8) qy4Var.c : (oh8) qy4Var.b;
        int i3 = this.a;
        if (i3 == 1) {
            oh8Var.a = ps9.y(oh8Var.a, min, 100.0f, 0.0f);
        } else if (i3 == 2) {
            oh8Var.b = ps9.y(oh8Var.b, min, 100.0f, 0.0f);
        } else if (i3 == 3) {
            oh8Var.c = ps9.y(oh8Var.c, min, 100.0f, 0.0f);
        } else if (i3 == 4) {
            oh8Var.d = ps9.y(oh8Var.d, min, 100.0f, 0.0f);
        } else if (i3 == 5) {
            oh8Var.e = ps9.y(oh8Var.e, min, 100.0f, 0.0f);
        }
        invalidate();
        ih8 ih8Var = this.w;
        if (ih8Var != null) {
            rh8 rh8Var = ((kh8) ih8Var).a;
            rh8Var.d();
            rj4 rj4Var = rh8Var.m0;
            if (rj4Var != null) {
                rj4Var.b(false, false, false);
            }
        }
        this.d = y;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        oh8 oh8Var;
        af9 af9Var = this.e;
        float f2 = af9Var.c / 5.0f;
        int i = 0;
        int i2 = 0;
        while (true) {
            f = af9Var.a;
            if (i2 >= 4) {
                break;
            }
            float f3 = f + f2 + (i2 * f2);
            float f4 = af9Var.b;
            canvas.drawLine(f3, f4, f3, f4 + af9Var.d, this.f);
            i2++;
        }
        float f5 = af9Var.b;
        canvas.drawLine(f, f5 + af9Var.d, f + af9Var.c, f5, this.h);
        qy4 qy4Var = this.x;
        int i3 = qy4Var.a;
        int i4 = 3;
        Paint paint = this.n;
        if (i3 == 0) {
            paint.setColor(-1);
            oh8Var = (oh8) qy4Var.b;
        } else if (i3 == 1) {
            paint.setColor(-1229492);
            oh8Var = (oh8) qy4Var.c;
        } else if (i3 == 2) {
            paint.setColor(-15667555);
            oh8Var = (oh8) qy4Var.d;
        } else if (i3 != 3) {
            oh8Var = null;
        } else {
            paint.setColor(-13404165);
            oh8Var = (oh8) qy4Var.e;
        }
        int i5 = 0;
        while (i5 < 5) {
            String format = i5 != 0 ? i5 != 1 ? i5 != 2 ? i5 != i4 ? i5 != 4 ? "" : String.format(Locale.US, "%.2f", Float.valueOf(oh8Var.e / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(oh8Var.d / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(oh8Var.c / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(oh8Var.b / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(oh8Var.a / 100.0f));
            TextPaint textPaint = this.r;
            canvas.drawText(format, (i5 * f2) + ds1.y(f2, textPaint.measureText(format), 2.0f, af9Var.a), (af9Var.b + af9Var.d) - bm.M(4.0f), textPaint);
            i5++;
            i4 = 3;
        }
        float[] a = oh8Var.a();
        invalidate();
        this.s.reset();
        while (true) {
            int length = a.length / 2;
            Path path = this.s;
            if (i >= length) {
                canvas.drawPath(path, paint);
                return;
            }
            float f6 = af9Var.a;
            int i6 = i << 1;
            if (i == 0) {
                path.moveTo((a[i6] * af9Var.c) + f6, ((1.0f - a[i6 + 1]) * af9Var.d) + af9Var.b);
            } else {
                path.lineTo((a[i6] * af9Var.c) + f6, ((1.0f - a[i6 + 1]) * af9Var.d) + af9Var.b);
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
                af9 af9Var = this.e;
                float f = af9Var.a;
                if (x >= f && x <= f + af9Var.c) {
                    float f2 = af9Var.b;
                    if (y >= f2 && y <= f2 + af9Var.d) {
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

    public void setDelegate(ih8 ih8Var) {
        this.w = ih8Var;
    }
}
