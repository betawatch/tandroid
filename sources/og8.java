// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.Locale;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class og8 extends View {
    public int a;
    public boolean b;
    public boolean c;
    public float d;
    public final ee9 e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final TextPaint r;
    private Path s;
    public ng8 w;
    public final cy4 x;

    public og8(Context context, cy4 cy4Var) {
        super(context);
        this.a = 0;
        this.c = true;
        this.e = new ee9();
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
        this.x = cy4Var;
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
            ee9 ee9Var = this.e;
            this.a = (int) Math.floor(nq1.y(x, ee9Var.a, ee9Var.c / 5.0f, 1.0f));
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
        cy4 cy4Var = this.x;
        int i2 = cy4Var.a;
        tg8 tg8Var = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? null : (tg8) cy4Var.e : (tg8) cy4Var.d : (tg8) cy4Var.c : (tg8) cy4Var.b;
        int i3 = this.a;
        if (i3 == 1) {
            tg8Var.a = kwb.f(tg8Var.a, min, 100.0f, 0.0f);
        } else if (i3 == 2) {
            tg8Var.b = kwb.f(tg8Var.b, min, 100.0f, 0.0f);
        } else if (i3 == 3) {
            tg8Var.c = kwb.f(tg8Var.c, min, 100.0f, 0.0f);
        } else if (i3 == 4) {
            tg8Var.d = kwb.f(tg8Var.d, min, 100.0f, 0.0f);
        } else if (i3 == 5) {
            tg8Var.e = kwb.f(tg8Var.e, min, 100.0f, 0.0f);
        }
        invalidate();
        ng8 ng8Var = this.w;
        if (ng8Var != null) {
            wg8 wg8Var = ((pg8) ng8Var).a;
            wg8Var.e();
            dj4 dj4Var = wg8Var.m0;
            if (dj4Var != null) {
                dj4Var.b(false, false, false);
            }
        }
        this.d = y;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        tg8 tg8Var;
        ee9 ee9Var = this.e;
        float f2 = ee9Var.c / 5.0f;
        int i = 0;
        int i2 = 0;
        while (true) {
            f = ee9Var.a;
            if (i2 >= 4) {
                break;
            }
            float f3 = f + f2 + (i2 * f2);
            float f4 = ee9Var.b;
            canvas.drawLine(f3, f4, f3, f4 + ee9Var.d, this.f);
            i2++;
        }
        float f5 = ee9Var.b;
        canvas.drawLine(f, f5 + ee9Var.d, f + ee9Var.c, f5, this.h);
        cy4 cy4Var = this.x;
        int i3 = cy4Var.a;
        int i4 = 3;
        Paint paint = this.n;
        if (i3 == 0) {
            paint.setColor(-1);
            tg8Var = (tg8) cy4Var.b;
        } else if (i3 == 1) {
            paint.setColor(-1229492);
            tg8Var = (tg8) cy4Var.c;
        } else if (i3 == 2) {
            paint.setColor(-15667555);
            tg8Var = (tg8) cy4Var.d;
        } else if (i3 != 3) {
            tg8Var = null;
        } else {
            paint.setColor(-13404165);
            tg8Var = (tg8) cy4Var.e;
        }
        int i5 = 0;
        while (i5 < 5) {
            String format = i5 != 0 ? i5 != 1 ? i5 != 2 ? i5 != i4 ? i5 != 4 ? "" : String.format(Locale.US, "%.2f", Float.valueOf(tg8Var.e / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(tg8Var.d / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(tg8Var.c / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(tg8Var.b / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(tg8Var.a / 100.0f));
            TextPaint textPaint = this.r;
            canvas.drawText(format, (i5 * f2) + nq1.y(f2, textPaint.measureText(format), 2.0f, ee9Var.a), (ee9Var.b + ee9Var.d) - bm.M(4.0f), textPaint);
            i5++;
            i4 = 3;
        }
        float[] a = tg8Var.a();
        invalidate();
        this.s.reset();
        while (true) {
            int length = a.length / 2;
            Path path = this.s;
            if (i >= length) {
                canvas.drawPath(path, paint);
                return;
            }
            float f6 = ee9Var.a;
            int i6 = i << 1;
            if (i == 0) {
                path.moveTo((a[i6] * ee9Var.c) + f6, ((1.0f - a[i6 + 1]) * ee9Var.d) + ee9Var.b);
            } else {
                path.lineTo((a[i6] * ee9Var.c) + f6, ((1.0f - a[i6 + 1]) * ee9Var.d) + ee9Var.b);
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
                ee9 ee9Var = this.e;
                float f = ee9Var.a;
                if (x >= f && x <= f + ee9Var.c) {
                    float f2 = ee9Var.b;
                    if (y >= f2 && y <= f2 + ee9Var.d) {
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

    public void setDelegate(ng8 ng8Var) {
        this.w = ng8Var;
    }
}
