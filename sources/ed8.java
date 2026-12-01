// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.Locale;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ed8 extends View {
    public int a;
    public boolean b;
    public boolean c;
    public float d;
    public final ra9 e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final TextPaint r;
    private Path s;
    public dd8 w;
    public final ow4 x;

    public ed8(Context context, ow4 ow4Var) {
        super(context);
        this.a = 0;
        this.c = true;
        this.e = new ra9();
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
        this.x = ow4Var;
        paint.setColor(-1711276033);
        paint.setStrokeWidth(gl.M(1.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setColor(-1711276033);
        paint2.setStrokeWidth(gl.M(2.0f));
        paint2.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(gl.M(2.0f));
        paint3.setStyle(style);
        textPaint.setColor(-4210753);
        textPaint.setTextSize(gl.M(13.0f));
    }

    public final void a(int i, MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (i == 1) {
            if (this.a != 0) {
                return;
            }
            ra9 ra9Var = this.e;
            this.a = (int) Math.floor(pp1.z(x, ra9Var.a, ra9Var.c / 5.0f, 1.0f));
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
        ow4 ow4Var = this.x;
        int i2 = ow4Var.a;
        jd8 jd8Var = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? null : (jd8) ow4Var.e : (jd8) ow4Var.d : (jd8) ow4Var.c : (jd8) ow4Var.b;
        int i3 = this.a;
        if (i3 == 1) {
            jd8Var.a = psb.f(jd8Var.a, min, 100.0f, 0.0f);
        } else if (i3 == 2) {
            jd8Var.b = psb.f(jd8Var.b, min, 100.0f, 0.0f);
        } else if (i3 == 3) {
            jd8Var.c = psb.f(jd8Var.c, min, 100.0f, 0.0f);
        } else if (i3 == 4) {
            jd8Var.d = psb.f(jd8Var.d, min, 100.0f, 0.0f);
        } else if (i3 == 5) {
            jd8Var.e = psb.f(jd8Var.e, min, 100.0f, 0.0f);
        }
        invalidate();
        dd8 dd8Var = this.w;
        if (dd8Var != null) {
            md8 md8Var = ((fd8) dd8Var).a;
            md8Var.d();
            qh4 qh4Var = md8Var.m0;
            if (qh4Var != null) {
                qh4Var.b(false, false, false);
            }
        }
        this.d = y;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        jd8 jd8Var;
        ra9 ra9Var = this.e;
        float f2 = ra9Var.c / 5.0f;
        int i = 0;
        int i2 = 0;
        while (true) {
            f = ra9Var.a;
            if (i2 >= 4) {
                break;
            }
            float f3 = f + f2 + (i2 * f2);
            float f4 = ra9Var.b;
            canvas.drawLine(f3, f4, f3, f4 + ra9Var.d, this.f);
            i2++;
        }
        float f5 = ra9Var.b;
        canvas.drawLine(f, f5 + ra9Var.d, f + ra9Var.c, f5, this.h);
        ow4 ow4Var = this.x;
        int i3 = ow4Var.a;
        int i4 = 3;
        Paint paint = this.n;
        if (i3 == 0) {
            paint.setColor(-1);
            jd8Var = (jd8) ow4Var.b;
        } else if (i3 == 1) {
            paint.setColor(-1229492);
            jd8Var = (jd8) ow4Var.c;
        } else if (i3 == 2) {
            paint.setColor(-15667555);
            jd8Var = (jd8) ow4Var.d;
        } else if (i3 != 3) {
            jd8Var = null;
        } else {
            paint.setColor(-13404165);
            jd8Var = (jd8) ow4Var.e;
        }
        int i5 = 0;
        while (i5 < 5) {
            String format = i5 != 0 ? i5 != 1 ? i5 != 2 ? i5 != i4 ? i5 != 4 ? "" : String.format(Locale.US, "%.2f", Float.valueOf(jd8Var.e / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(jd8Var.d / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(jd8Var.c / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(jd8Var.b / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(jd8Var.a / 100.0f));
            TextPaint textPaint = this.r;
            canvas.drawText(format, (i5 * f2) + pp1.z(f2, textPaint.measureText(format), 2.0f, ra9Var.a), (ra9Var.b + ra9Var.d) - gl.M(4.0f), textPaint);
            i5++;
            i4 = 3;
        }
        float[] a = jd8Var.a();
        invalidate();
        this.s.reset();
        while (true) {
            int length = a.length / 2;
            Path path = this.s;
            if (i >= length) {
                canvas.drawPath(path, paint);
                return;
            }
            float f6 = ra9Var.a;
            int i6 = i << 1;
            if (i == 0) {
                path.moveTo((a[i6] * ra9Var.c) + f6, ((1.0f - a[i6 + 1]) * ra9Var.d) + ra9Var.b);
            } else {
                path.lineTo((a[i6] * ra9Var.c) + f6, ((1.0f - a[i6 + 1]) * ra9Var.d) + ra9Var.b);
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
                ra9 ra9Var = this.e;
                float f = ra9Var.a;
                if (x >= f && x <= f + ra9Var.c) {
                    float f2 = ra9Var.b;
                    if (y >= f2 && y <= f2 + ra9Var.d) {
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

    public void setDelegate(dd8 dd8Var) {
        this.w = dd8Var;
    }
}
