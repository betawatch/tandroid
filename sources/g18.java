// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class g18 extends i54 {
    public final Paint h;
    public long n;
    public float r;
    public float s;
    public int w;
    public int x;
    public final /* synthetic */ yfb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g18(yfb yfbVar, Context context, tq3 tq3Var) {
        super(context, tq3Var);
        this.y = yfbVar;
        Paint paint = new Paint();
        this.h = paint;
        setWillNotDraw(false);
        paint.setStrokeWidth(gl.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.y.g2) {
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
        yfb yfbVar = this.y;
        p54 p54Var = yfbVar.z0;
        if (p54Var == null || p54Var.r || !p54Var.n) {
            i = 0;
            i2 = 0;
        } else {
            i = p54Var.getStickyX();
            i2 = yfbVar.z0.getStickyY();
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
                this.r = sw6.A(min, 150.0f, f, 1.0f);
                invalidate();
            }
        } else if (f != 0.0f) {
            this.r = pp1.x(min, 150.0f, f, 0.0f);
            invalidate();
        }
        float f2 = this.s;
        if (i2 != 0) {
            if (f2 != 1.0f) {
                this.s = sw6.A(min, 150.0f, f2, 1.0f);
                invalidate();
            }
        } else if (f2 != 0.0f) {
            this.s = pp1.x(min, 150.0f, f2, 0.0f);
            invalidate();
        }
        float f3 = this.s;
        Paint paint = this.h;
        if (f3 != 0.0f) {
            paint.setAlpha((int) (f3 * 255.0f));
            int i3 = this.x;
            if (i3 == 1) {
                measuredHeight = gl.M(64.0f);
            } else if (i3 == 2) {
                measuredHeight2 = getMeasuredHeight() / 2.0f;
                float f4 = measuredHeight2;
                canvas2 = canvas;
                canvas2.drawLine(0.0f, f4, getMeasuredWidth(), f4, paint);
            } else {
                measuredHeight = getMeasuredHeight() - gl.M(64.0f);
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
                measuredWidth = gl.M(8.0f);
            } else {
                if (i4 == 2) {
                    measuredWidth2 = getMeasuredWidth() / 2.0f;
                    float f6 = measuredWidth2;
                    canvas2.drawLine(f6, 0.0f, f6, getMeasuredHeight(), paint);
                }
                measuredWidth = getMeasuredWidth() - gl.M(8.0f);
            }
            measuredWidth2 = measuredWidth;
            float f62 = measuredWidth2;
            canvas2.drawLine(f62, 0.0f, f62, getMeasuredHeight(), paint);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        yfb yfbVar = this.y;
        g18 g18Var = yfbVar.H0;
        if (yfbVar.H1 <= 0) {
            yfbVar.H1 = g18Var.getMeasuredWidth();
        }
        if (yfbVar.I1 <= 0) {
            yfbVar.I1 = g18Var.getMeasuredHeight();
        }
        yfbVar.G0();
    }
}
