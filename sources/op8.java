// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.Locale;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class op8 extends View {
    public int a;
    public boolean b;
    public boolean c;
    public float d;
    public final sn9 e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final TextPaint r;
    private Path s;
    public np8 w;
    public final y35 x;

    public op8(Context context, y35 y35Var) {
        super(context);
        this.a = 0;
        this.c = true;
        this.e = new sn9();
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
        this.x = y35Var;
        paint.setColor(-1711276033);
        paint.setStrokeWidth(cn.M(1.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setColor(-1711276033);
        paint2.setStrokeWidth(cn.M(2.0f));
        paint2.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(cn.M(2.0f));
        paint3.setStyle(style);
        textPaint.setColor(-4210753);
        textPaint.setTextSize(cn.M(13.0f));
    }

    public final void a(int i, MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (i == 1) {
            if (this.a != 0) {
                return;
            }
            sn9 sn9Var = this.e;
            this.a = (int) Math.floor(ds1.x(x, sn9Var.a, sn9Var.c / 5.0f, 1.0f));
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
        y35 y35Var = this.x;
        int i2 = y35Var.a;
        tp8 tp8Var = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? null : (tp8) y35Var.e : (tp8) y35Var.d : (tp8) y35Var.c : (tp8) y35Var.b;
        int i3 = this.a;
        if (i3 == 1) {
            tp8Var.a = xyb.y(tp8Var.a, min, 100.0f, 0.0f);
        } else if (i3 == 2) {
            tp8Var.b = xyb.y(tp8Var.b, min, 100.0f, 0.0f);
        } else if (i3 == 3) {
            tp8Var.c = xyb.y(tp8Var.c, min, 100.0f, 0.0f);
        } else if (i3 == 4) {
            tp8Var.d = xyb.y(tp8Var.d, min, 100.0f, 0.0f);
        } else if (i3 == 5) {
            tp8Var.e = xyb.y(tp8Var.e, min, 100.0f, 0.0f);
        }
        invalidate();
        np8 np8Var = this.w;
        if (np8Var != null) {
            wp8 wp8Var = ((pp8) np8Var).a;
            wp8Var.d();
            ko4 ko4Var = wp8Var.p0;
            if (ko4Var != null) {
                ko4Var.b(false, false, false);
            }
        }
        this.d = y;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        tp8 tp8Var;
        sn9 sn9Var = this.e;
        float f2 = sn9Var.c / 5.0f;
        int i = 0;
        int i2 = 0;
        while (true) {
            f = sn9Var.a;
            if (i2 >= 4) {
                break;
            }
            float f3 = f + f2 + (i2 * f2);
            float f4 = sn9Var.b;
            canvas.drawLine(f3, f4, f3, f4 + sn9Var.d, this.f);
            i2++;
        }
        float f5 = sn9Var.b;
        canvas.drawLine(f, f5 + sn9Var.d, f + sn9Var.c, f5, this.h);
        y35 y35Var = this.x;
        int i3 = y35Var.a;
        int i4 = 3;
        Paint paint = this.n;
        if (i3 == 0) {
            paint.setColor(-1);
            tp8Var = (tp8) y35Var.b;
        } else if (i3 == 1) {
            paint.setColor(-1229492);
            tp8Var = (tp8) y35Var.c;
        } else if (i3 == 2) {
            paint.setColor(-15667555);
            tp8Var = (tp8) y35Var.d;
        } else if (i3 != 3) {
            tp8Var = null;
        } else {
            paint.setColor(-13404165);
            tp8Var = (tp8) y35Var.e;
        }
        int i5 = 0;
        while (i5 < 5) {
            String format = i5 != 0 ? i5 != 1 ? i5 != 2 ? i5 != i4 ? i5 != 4 ? "" : String.format(Locale.US, "%.2f", Float.valueOf(tp8Var.e / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(tp8Var.d / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(tp8Var.c / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(tp8Var.b / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(tp8Var.a / 100.0f));
            TextPaint textPaint = this.r;
            canvas.drawText(format, (i5 * f2) + ds1.x(f2, textPaint.measureText(format), 2.0f, sn9Var.a), (sn9Var.b + sn9Var.d) - cn.M(4.0f), textPaint);
            i5++;
            i4 = 3;
        }
        float[] a = tp8Var.a();
        invalidate();
        this.s.reset();
        while (true) {
            int length = a.length / 2;
            Path path = this.s;
            if (i >= length) {
                canvas.drawPath(path, paint);
                return;
            }
            float f6 = sn9Var.a;
            int i6 = i << 1;
            if (i == 0) {
                path.moveTo((a[i6] * sn9Var.c) + f6, ((1.0f - a[i6 + 1]) * sn9Var.d) + sn9Var.b);
            } else {
                path.lineTo((a[i6] * sn9Var.c) + f6, ((1.0f - a[i6 + 1]) * sn9Var.d) + sn9Var.b);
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
                sn9 sn9Var = this.e;
                float f = sn9Var.a;
                if (x >= f && x <= f + sn9Var.c) {
                    float f2 = sn9Var.b;
                    if (y >= f2 && y <= f2 + sn9Var.d) {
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

    public void setDelegate(np8 np8Var) {
        this.w = np8Var;
    }
}
