// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class d56 extends z64 {
    public final Paint h;
    public long n;
    public float r;
    public float s;
    public final /* synthetic */ yk8 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d56(yk8 yk8Var, Context context, wl4 wl4Var) {
        super(context, wl4Var);
        this.w = yk8Var;
        Paint paint = new Paint();
        this.h = paint;
        setWillNotDraw(false);
        paint.setStrokeWidth(bm.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        Canvas canvas2;
        super.onDraw(canvas);
        long min = Math.min(16L, System.currentTimeMillis() - this.n);
        this.n = System.currentTimeMillis();
        yk8 yk8Var = this.w;
        g74 g74Var = yk8Var.t0;
        if (g74Var == null || g74Var.r || !g74Var.n) {
            i = 0;
            i2 = 0;
        } else {
            i = g74Var.getStickyX();
            i2 = yk8Var.t0.getStickyY();
        }
        float f = this.r;
        if (i != 0) {
            if (f != 1.0f) {
                this.r = d37.w(min, 150.0f, f, 1.0f);
                invalidate();
            }
        } else if (f != 0.0f) {
            this.r = ds1.w(min, 150.0f, f, 0.0f);
            invalidate();
        }
        float f2 = this.s;
        if (i2 != 0) {
            if (f2 != 1.0f) {
                this.s = d37.w(min, 150.0f, f2, 1.0f);
                invalidate();
            }
        } else if (f2 != 0.0f) {
            this.s = ds1.w(min, 150.0f, f2, 0.0f);
            invalidate();
        }
        float f3 = this.s;
        Paint paint = this.h;
        if (f3 != 0.0f) {
            paint.setAlpha((int) (f3 * 255.0f));
            float measuredHeight = getMeasuredHeight() / 2.0f;
            canvas2 = canvas;
            canvas2.drawLine(0.0f, measuredHeight, getMeasuredWidth(), measuredHeight, paint);
        } else {
            canvas2 = canvas;
        }
        float f4 = this.r;
        if (f4 != 0.0f) {
            paint.setAlpha((int) (f4 * 255.0f));
            float measuredWidth = getMeasuredWidth() / 2.0f;
            canvas2.drawLine(measuredWidth, 0.0f, measuredWidth, getMeasuredHeight(), paint);
        }
    }
}
