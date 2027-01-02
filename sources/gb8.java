// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.Locale;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gb8 extends View {
    public int a;
    public boolean b;
    public boolean c;
    public float d;
    public final z69 e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final TextPaint r;
    private Path s;
    public fb8 w;
    public final jv4 x;

    public gb8(Context context, jv4 jv4Var) {
        super(context);
        this.a = 0;
        this.c = true;
        this.e = new z69();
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
        this.x = jv4Var;
        paint.setColor(-1711276033);
        paint.setStrokeWidth(pm.M(1.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setColor(-1711276033);
        paint2.setStrokeWidth(pm.M(2.0f));
        paint2.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(pm.M(2.0f));
        paint3.setStyle(style);
        textPaint.setColor(-4210753);
        textPaint.setTextSize(pm.M(13.0f));
    }

    public final void a(int i, MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (i == 1) {
            if (this.a != 0) {
                return;
            }
            z69 z69Var = this.e;
            this.a = (int) Math.floor(op1.x(x, z69Var.a, z69Var.c / 5.0f, 1.0f));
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
        jv4 jv4Var = this.x;
        int i2 = jv4Var.a;
        lb8 lb8Var = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? null : (lb8) jv4Var.e : (lb8) jv4Var.d : (lb8) jv4Var.c : (lb8) jv4Var.b;
        int i3 = this.a;
        if (i3 == 1) {
            lb8Var.a = dja.x(lb8Var.a, min, 100.0f, 0.0f);
        } else if (i3 == 2) {
            lb8Var.b = dja.x(lb8Var.b, min, 100.0f, 0.0f);
        } else if (i3 == 3) {
            lb8Var.c = dja.x(lb8Var.c, min, 100.0f, 0.0f);
        } else if (i3 == 4) {
            lb8Var.d = dja.x(lb8Var.d, min, 100.0f, 0.0f);
        } else if (i3 == 5) {
            lb8Var.e = dja.x(lb8Var.e, min, 100.0f, 0.0f);
        }
        invalidate();
        fb8 fb8Var = this.w;
        if (fb8Var != null) {
            ob8 ob8Var = ((hb8) fb8Var).a;
            ob8Var.d();
            jg4 jg4Var = ob8Var.p0;
            if (jg4Var != null) {
                jg4Var.b(false, false, false);
            }
        }
        this.d = y;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        lb8 lb8Var;
        z69 z69Var = this.e;
        float f2 = z69Var.c / 5.0f;
        int i = 0;
        int i2 = 0;
        while (true) {
            f = z69Var.a;
            if (i2 >= 4) {
                break;
            }
            float f3 = f + f2 + (i2 * f2);
            float f4 = z69Var.b;
            canvas.drawLine(f3, f4, f3, f4 + z69Var.d, this.f);
            i2++;
        }
        float f5 = z69Var.b;
        canvas.drawLine(f, f5 + z69Var.d, f + z69Var.c, f5, this.h);
        jv4 jv4Var = this.x;
        int i3 = jv4Var.a;
        int i4 = 3;
        Paint paint = this.n;
        if (i3 == 0) {
            paint.setColor(-1);
            lb8Var = (lb8) jv4Var.b;
        } else if (i3 == 1) {
            paint.setColor(-1229492);
            lb8Var = (lb8) jv4Var.c;
        } else if (i3 == 2) {
            paint.setColor(-15667555);
            lb8Var = (lb8) jv4Var.d;
        } else if (i3 != 3) {
            lb8Var = null;
        } else {
            paint.setColor(-13404165);
            lb8Var = (lb8) jv4Var.e;
        }
        int i5 = 0;
        while (i5 < 5) {
            String format = i5 != 0 ? i5 != 1 ? i5 != 2 ? i5 != i4 ? i5 != 4 ? "" : String.format(Locale.US, "%.2f", Float.valueOf(lb8Var.e / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(lb8Var.d / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(lb8Var.c / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(lb8Var.b / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(lb8Var.a / 100.0f));
            TextPaint textPaint = this.r;
            canvas.drawText(format, (i5 * f2) + op1.x(f2, textPaint.measureText(format), 2.0f, z69Var.a), (z69Var.b + z69Var.d) - pm.M(4.0f), textPaint);
            i5++;
            i4 = 3;
        }
        float[] a = lb8Var.a();
        invalidate();
        this.s.reset();
        while (true) {
            int length = a.length / 2;
            Path path = this.s;
            if (i >= length) {
                canvas.drawPath(path, paint);
                return;
            }
            float f6 = z69Var.a;
            int i6 = i << 1;
            if (i == 0) {
                path.moveTo((a[i6] * z69Var.c) + f6, ((1.0f - a[i6 + 1]) * z69Var.d) + z69Var.b);
            } else {
                path.lineTo((a[i6] * z69Var.c) + f6, ((1.0f - a[i6 + 1]) * z69Var.d) + z69Var.b);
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
                z69 z69Var = this.e;
                float f = z69Var.a;
                if (x >= f && x <= f + z69Var.c) {
                    float f2 = z69Var.b;
                    if (y >= f2 && y <= f2 + z69Var.d) {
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

    public void setDelegate(fb8 fb8Var) {
        this.w = fb8Var;
    }
}
