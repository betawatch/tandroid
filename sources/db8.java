// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.Locale;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class db8 extends View {
    public int a;
    public boolean b;
    public boolean c;
    public float d;
    public final p89 e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final TextPaint r;
    private Path s;
    public cb8 w;
    public final sv4 x;

    public db8(Context context, sv4 sv4Var) {
        super(context);
        this.a = 0;
        this.c = true;
        this.e = new p89();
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
        paint.setStrokeWidth(hm.L(1.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setColor(-1711276033);
        paint2.setStrokeWidth(hm.L(2.0f));
        paint2.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(hm.L(2.0f));
        paint3.setStyle(style);
        textPaint.setColor(-4210753);
        textPaint.setTextSize(hm.L(13.0f));
    }

    public final void a(int i, MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (i == 1) {
            if (this.a != 0) {
                return;
            }
            p89 p89Var = this.e;
            this.a = (int) Math.floor(bq1.z(x, p89Var.a, p89Var.c / 5.0f, 1.0f));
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
        ib8 ib8Var = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? null : (ib8) sv4Var.e : (ib8) sv4Var.d : (ib8) sv4Var.c : (ib8) sv4Var.b;
        int i3 = this.a;
        if (i3 == 1) {
            ib8Var.a = yqb.f(ib8Var.a, min, 100.0f, 0.0f);
        } else if (i3 == 2) {
            ib8Var.b = yqb.f(ib8Var.b, min, 100.0f, 0.0f);
        } else if (i3 == 3) {
            ib8Var.c = yqb.f(ib8Var.c, min, 100.0f, 0.0f);
        } else if (i3 == 4) {
            ib8Var.d = yqb.f(ib8Var.d, min, 100.0f, 0.0f);
        } else if (i3 == 5) {
            ib8Var.e = yqb.f(ib8Var.e, min, 100.0f, 0.0f);
        }
        invalidate();
        cb8 cb8Var = this.w;
        if (cb8Var != null) {
            kb8 kb8Var = ((eb8) cb8Var).a;
            kb8Var.e();
            vg4 vg4Var = kb8Var.m0;
            if (vg4Var != null) {
                vg4Var.b(false, false, false);
            }
        }
        this.d = y;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        ib8 ib8Var;
        p89 p89Var = this.e;
        float f2 = p89Var.c / 5.0f;
        int i = 0;
        int i2 = 0;
        while (true) {
            f = p89Var.a;
            if (i2 >= 4) {
                break;
            }
            float f3 = f + f2 + (i2 * f2);
            float f4 = p89Var.b;
            canvas.drawLine(f3, f4, f3, f4 + p89Var.d, this.f);
            i2++;
        }
        float f5 = p89Var.b;
        canvas.drawLine(f, f5 + p89Var.d, f + p89Var.c, f5, this.h);
        sv4 sv4Var = this.x;
        int i3 = sv4Var.a;
        int i4 = 3;
        Paint paint = this.n;
        if (i3 == 0) {
            paint.setColor(-1);
            ib8Var = (ib8) sv4Var.b;
        } else if (i3 == 1) {
            paint.setColor(-1229492);
            ib8Var = (ib8) sv4Var.c;
        } else if (i3 == 2) {
            paint.setColor(-15667555);
            ib8Var = (ib8) sv4Var.d;
        } else if (i3 != 3) {
            ib8Var = null;
        } else {
            paint.setColor(-13404165);
            ib8Var = (ib8) sv4Var.e;
        }
        int i5 = 0;
        while (i5 < 5) {
            String format = i5 != 0 ? i5 != 1 ? i5 != 2 ? i5 != i4 ? i5 != 4 ? "" : String.format(Locale.US, "%.2f", Float.valueOf(ib8Var.e / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(ib8Var.d / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(ib8Var.c / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(ib8Var.b / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(ib8Var.a / 100.0f));
            TextPaint textPaint = this.r;
            canvas.drawText(format, (i5 * f2) + bq1.z(f2, textPaint.measureText(format), 2.0f, p89Var.a), (p89Var.b + p89Var.d) - hm.L(4.0f), textPaint);
            i5++;
            i4 = 3;
        }
        float[] a = ib8Var.a();
        invalidate();
        this.s.reset();
        while (true) {
            int length = a.length / 2;
            Path path = this.s;
            if (i >= length) {
                canvas.drawPath(path, paint);
                return;
            }
            float f6 = p89Var.a;
            int i6 = i << 1;
            if (i == 0) {
                path.moveTo((a[i6] * p89Var.c) + f6, ((1.0f - a[i6 + 1]) * p89Var.d) + p89Var.b);
            } else {
                path.lineTo((a[i6] * p89Var.c) + f6, ((1.0f - a[i6 + 1]) * p89Var.d) + p89Var.b);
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
                p89 p89Var = this.e;
                float f = p89Var.a;
                if (x >= f && x <= f + p89Var.c) {
                    float f2 = p89Var.b;
                    if (y >= f2 && y <= f2 + p89Var.d) {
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

    public void setDelegate(cb8 cb8Var) {
        this.w = cb8Var;
    }
}
