// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.Locale;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ud8 extends View {
    public int a;
    public boolean b;
    public boolean c;
    public float d;
    public final jb9 e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final TextPaint r;
    private Path s;
    public td8 w;
    public final jx4 x;

    public ud8(Context context, jx4 jx4Var) {
        super(context);
        this.a = 0;
        this.c = true;
        this.e = new jb9();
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
        this.x = jx4Var;
        paint.setColor(-1711276033);
        paint.setStrokeWidth(ol.M(1.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setColor(-1711276033);
        paint2.setStrokeWidth(ol.M(2.0f));
        paint2.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(ol.M(2.0f));
        paint3.setStyle(style);
        textPaint.setColor(-4210753);
        textPaint.setTextSize(ol.M(13.0f));
    }

    public final void a(int i, MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (i == 1) {
            if (this.a != 0) {
                return;
            }
            jb9 jb9Var = this.e;
            this.a = (int) Math.floor(cq1.z(x, jb9Var.a, jb9Var.c / 5.0f, 1.0f));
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
        jx4 jx4Var = this.x;
        int i2 = jx4Var.a;
        zd8 zd8Var = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? null : (zd8) jx4Var.e : (zd8) jx4Var.d : (zd8) jx4Var.c : (zd8) jx4Var.b;
        int i3 = this.a;
        if (i3 == 1) {
            zd8Var.a = utb.f(zd8Var.a, min, 100.0f, 0.0f);
        } else if (i3 == 2) {
            zd8Var.b = utb.f(zd8Var.b, min, 100.0f, 0.0f);
        } else if (i3 == 3) {
            zd8Var.c = utb.f(zd8Var.c, min, 100.0f, 0.0f);
        } else if (i3 == 4) {
            zd8Var.d = utb.f(zd8Var.d, min, 100.0f, 0.0f);
        } else if (i3 == 5) {
            zd8Var.e = utb.f(zd8Var.e, min, 100.0f, 0.0f);
        }
        invalidate();
        td8 td8Var = this.w;
        if (td8Var != null) {
            ce8 ce8Var = ((vd8) td8Var).a;
            ce8Var.d();
            mi4 mi4Var = ce8Var.m0;
            if (mi4Var != null) {
                mi4Var.b(false, false, false);
            }
        }
        this.d = y;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        zd8 zd8Var;
        jb9 jb9Var = this.e;
        float f2 = jb9Var.c / 5.0f;
        int i = 0;
        int i2 = 0;
        while (true) {
            f = jb9Var.a;
            if (i2 >= 4) {
                break;
            }
            float f3 = f + f2 + (i2 * f2);
            float f4 = jb9Var.b;
            canvas.drawLine(f3, f4, f3, f4 + jb9Var.d, this.f);
            i2++;
        }
        float f5 = jb9Var.b;
        canvas.drawLine(f, f5 + jb9Var.d, f + jb9Var.c, f5, this.h);
        jx4 jx4Var = this.x;
        int i3 = jx4Var.a;
        int i4 = 3;
        Paint paint = this.n;
        if (i3 == 0) {
            paint.setColor(-1);
            zd8Var = (zd8) jx4Var.b;
        } else if (i3 == 1) {
            paint.setColor(-1229492);
            zd8Var = (zd8) jx4Var.c;
        } else if (i3 == 2) {
            paint.setColor(-15667555);
            zd8Var = (zd8) jx4Var.d;
        } else if (i3 != 3) {
            zd8Var = null;
        } else {
            paint.setColor(-13404165);
            zd8Var = (zd8) jx4Var.e;
        }
        int i5 = 0;
        while (i5 < 5) {
            String format = i5 != 0 ? i5 != 1 ? i5 != 2 ? i5 != i4 ? i5 != 4 ? "" : String.format(Locale.US, "%.2f", Float.valueOf(zd8Var.e / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(zd8Var.d / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(zd8Var.c / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(zd8Var.b / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(zd8Var.a / 100.0f));
            TextPaint textPaint = this.r;
            canvas.drawText(format, (i5 * f2) + cq1.z(f2, textPaint.measureText(format), 2.0f, jb9Var.a), (jb9Var.b + jb9Var.d) - ol.M(4.0f), textPaint);
            i5++;
            i4 = 3;
        }
        float[] a = zd8Var.a();
        invalidate();
        this.s.reset();
        while (true) {
            int length = a.length / 2;
            Path path = this.s;
            if (i >= length) {
                canvas.drawPath(path, paint);
                return;
            }
            float f6 = jb9Var.a;
            int i6 = i << 1;
            if (i == 0) {
                path.moveTo((a[i6] * jb9Var.c) + f6, ((1.0f - a[i6 + 1]) * jb9Var.d) + jb9Var.b);
            } else {
                path.lineTo((a[i6] * jb9Var.c) + f6, ((1.0f - a[i6 + 1]) * jb9Var.d) + jb9Var.b);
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
                jb9 jb9Var = this.e;
                float f = jb9Var.a;
                if (x >= f && x <= f + jb9Var.c) {
                    float f2 = jb9Var.b;
                    if (y >= f2 && y <= f2 + jb9Var.d) {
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

    public void setDelegate(td8 td8Var) {
        this.w = td8Var;
    }
}
