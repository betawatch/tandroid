// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dc8 extends v94 {
    public final Paint h;
    public long n;
    public float r;
    public float s;
    public int w;
    public int x;
    public final /* synthetic */ vsb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc8(vsb vsbVar, Context context, kn4 kn4Var) {
        super(context, kn4Var);
        this.y = vsbVar;
        Paint paint = new Paint();
        this.h = paint;
        setWillNotDraw(false);
        paint.setStrokeWidth(cm.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.y.U1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        Canvas canvas2;
        int measuredWidth;
        float measuredWidth2;
        int measuredHeight;
        float measuredHeight2;
        super.onDraw(canvas);
        long min = Math.min(16L, System.currentTimeMillis() - this.n);
        this.n = System.currentTimeMillis();
        vsb vsbVar = this.y;
        ca4 ca4Var = vsbVar.n0;
        if (ca4Var == null || ca4Var.r || !ca4Var.n) {
            i = 0;
            i2 = 0;
        } else {
            i = ca4Var.getStickyX();
            i2 = vsbVar.n0.getStickyY();
        }
        if (i != 0) {
            this.w = i;
        }
        if (i2 != 0) {
            this.x = i2;
        }
        float f = this.r;
        if (i != 0) {
            if (f != 1.0f) {
                this.r = ny6.A(min, 150.0f, f, 1.0f);
                invalidate();
            }
        } else if (f != 0.0f) {
            this.r = fr1.v(min, 150.0f, f, 0.0f);
            invalidate();
        }
        float f2 = this.s;
        if (i2 != 0) {
            if (f2 != 1.0f) {
                this.s = ny6.A(min, 150.0f, f2, 1.0f);
                invalidate();
            }
        } else if (f2 != 0.0f) {
            this.s = fr1.v(min, 150.0f, f2, 0.0f);
            invalidate();
        }
        float f3 = this.s;
        Paint paint = this.h;
        if (f3 != 0.0f) {
            paint.setAlpha((int) (f3 * 255.0f));
            int i3 = this.x;
            if (i3 == 1) {
                measuredHeight = cm.M(64.0f);
            } else if (i3 == 2) {
                measuredHeight2 = getMeasuredHeight() / 2.0f;
                float f4 = measuredHeight2;
                canvas2 = canvas;
                canvas2.drawLine(0.0f, f4, getMeasuredWidth(), f4, paint);
            } else {
                measuredHeight = getMeasuredHeight() - cm.M(64.0f);
            }
            measuredHeight2 = measuredHeight;
            float f42 = measuredHeight2;
            canvas2 = canvas;
            canvas2.drawLine(0.0f, f42, getMeasuredWidth(), f42, paint);
        } else {
            canvas2 = canvas;
        }
        float f5 = this.r;
        if (f5 != 0.0f) {
            paint.setAlpha((int) (f5 * 255.0f));
            int i4 = this.w;
            if (i4 == 1) {
                measuredWidth = cm.M(8.0f);
            } else {
                if (i4 == 2) {
                    measuredWidth2 = getMeasuredWidth() / 2.0f;
                    float f6 = measuredWidth2;
                    canvas2.drawLine(f6, 0.0f, f6, getMeasuredHeight(), paint);
                }
                measuredWidth = getMeasuredWidth() - cm.M(8.0f);
            }
            measuredWidth2 = measuredWidth;
            float f62 = measuredWidth2;
            canvas2.drawLine(f62, 0.0f, f62, getMeasuredHeight(), paint);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        vsb vsbVar = this.y;
        dc8 dc8Var = vsbVar.v0;
        if (vsbVar.v1 <= 0) {
            vsbVar.v1 = dc8Var.getMeasuredWidth();
        }
        if (vsbVar.w1 <= 0) {
            vsbVar.w1 = dc8Var.getMeasuredHeight();
        }
        vsbVar.B0();
    }
}
