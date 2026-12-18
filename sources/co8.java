// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.Locale;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class co8 extends View {
    public int a;
    public boolean b;
    public boolean c;
    public float d;
    public final yl9 e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final TextPaint r;
    private Path s;
    public bo8 w;
    public final u25 x;

    public co8(Context context, u25 u25Var) {
        super(context);
        this.a = 0;
        this.c = true;
        this.e = new yl9();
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
        this.x = u25Var;
        paint.setColor(-1711276033);
        paint.setStrokeWidth(cm.M(1.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setColor(-1711276033);
        paint2.setStrokeWidth(cm.M(2.0f));
        paint2.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(cm.M(2.0f));
        paint3.setStyle(style);
        textPaint.setColor(-4210753);
        textPaint.setTextSize(cm.M(13.0f));
    }

    public final void a(int i, MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (i == 1) {
            if (this.a != 0) {
                return;
            }
            yl9 yl9Var = this.e;
            this.a = (int) Math.floor(fr1.x(x, yl9Var.a, yl9Var.c / 5.0f, 1.0f));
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
        u25 u25Var = this.x;
        int i2 = u25Var.a;
        ho8 ho8Var = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? null : (ho8) u25Var.e : (ho8) u25Var.d : (ho8) u25Var.c : (ho8) u25Var.b;
        int i3 = this.a;
        if (i3 == 1) {
            ho8Var.a = cyb.y(ho8Var.a, min, 100.0f, 0.0f);
        } else if (i3 == 2) {
            ho8Var.b = cyb.y(ho8Var.b, min, 100.0f, 0.0f);
        } else if (i3 == 3) {
            ho8Var.c = cyb.y(ho8Var.c, min, 100.0f, 0.0f);
        } else if (i3 == 4) {
            ho8Var.d = cyb.y(ho8Var.d, min, 100.0f, 0.0f);
        } else if (i3 == 5) {
            ho8Var.e = cyb.y(ho8Var.e, min, 100.0f, 0.0f);
        }
        invalidate();
        bo8 bo8Var = this.w;
        if (bo8Var != null) {
            ko8 ko8Var = ((do8) bo8Var).a;
            ko8Var.d();
            gn4 gn4Var = ko8Var.p0;
            if (gn4Var != null) {
                gn4Var.b(false, false, false);
            }
        }
        this.d = y;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        ho8 ho8Var;
        yl9 yl9Var = this.e;
        float f2 = yl9Var.c / 5.0f;
        int i = 0;
        int i2 = 0;
        while (true) {
            f = yl9Var.a;
            if (i2 >= 4) {
                break;
            }
            float f3 = f + f2 + (i2 * f2);
            float f4 = yl9Var.b;
            canvas.drawLine(f3, f4, f3, f4 + yl9Var.d, this.f);
            i2++;
        }
        float f5 = yl9Var.b;
        canvas.drawLine(f, f5 + yl9Var.d, f + yl9Var.c, f5, this.h);
        u25 u25Var = this.x;
        int i3 = u25Var.a;
        int i4 = 3;
        Paint paint = this.n;
        if (i3 == 0) {
            paint.setColor(-1);
            ho8Var = (ho8) u25Var.b;
        } else if (i3 == 1) {
            paint.setColor(-1229492);
            ho8Var = (ho8) u25Var.c;
        } else if (i3 == 2) {
            paint.setColor(-15667555);
            ho8Var = (ho8) u25Var.d;
        } else if (i3 != 3) {
            ho8Var = null;
        } else {
            paint.setColor(-13404165);
            ho8Var = (ho8) u25Var.e;
        }
        int i5 = 0;
        while (i5 < 5) {
            String format = i5 != 0 ? i5 != 1 ? i5 != 2 ? i5 != i4 ? i5 != 4 ? "" : String.format(Locale.US, "%.2f", Float.valueOf(ho8Var.e / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(ho8Var.d / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(ho8Var.c / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(ho8Var.b / 100.0f)) : String.format(Locale.US, "%.2f", Float.valueOf(ho8Var.a / 100.0f));
            TextPaint textPaint = this.r;
            canvas.drawText(format, (i5 * f2) + fr1.x(f2, textPaint.measureText(format), 2.0f, yl9Var.a), (yl9Var.b + yl9Var.d) - cm.M(4.0f), textPaint);
            i5++;
            i4 = 3;
        }
        float[] a = ho8Var.a();
        invalidate();
        this.s.reset();
        while (true) {
            int length = a.length / 2;
            Path path = this.s;
            if (i >= length) {
                canvas.drawPath(path, paint);
                return;
            }
            float f6 = yl9Var.a;
            int i6 = i << 1;
            if (i == 0) {
                path.moveTo((a[i6] * yl9Var.c) + f6, ((1.0f - a[i6 + 1]) * yl9Var.d) + yl9Var.b);
            } else {
                path.lineTo((a[i6] * yl9Var.c) + f6, ((1.0f - a[i6 + 1]) * yl9Var.d) + yl9Var.b);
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
                yl9 yl9Var = this.e;
                float f = yl9Var.a;
                if (x >= f && x <= f + yl9Var.c) {
                    float f2 = yl9Var.b;
                    if (y >= f2 && y <= f2 + yl9Var.d) {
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

    public void setDelegate(bo8 bo8Var) {
        this.w = bo8Var;
    }
}
