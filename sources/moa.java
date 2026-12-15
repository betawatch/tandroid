// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
import java.util.Random;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class moa extends View implements vxb {
    public Random a;
    public Paint b;
    public Paint c;
    public Paint d;
    public Paint e;
    public float f;
    public float h;
    public float n;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        Paint paint = this.c;
        Paint paint2 = this.b;
        super.onDraw(canvas);
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), rv7.d4, 31);
        float f2 = 3.0f;
        int measuredWidth = (getMeasuredWidth() / 2) - bm.M(3.0f);
        int M = bm.M(1.0f) + ((bm.M(1.0f) + measuredWidth) * 7);
        f73 f73Var = f73.g;
        float f3 = this.f;
        float interpolation = f73Var.getInterpolation(f3 > 0.4f ? (f3 - 0.4f) / 0.6f : 0.0f);
        float f4 = (this.n * interpolation) + ((1.0f - interpolation) * this.h);
        canvas.save();
        canvas.translate(0.0f, (-ps9.f(4.0f, getMeasuredHeight(), M)) * f4);
        int i = 0;
        for (int i2 = 7; i < i2; i2 = 7) {
            int M2 = ((bm.M(1.0f) + measuredWidth) * i) + bm.M(f2);
            RectF rectF = bm.P;
            float f5 = M2;
            float f6 = M2 + measuredWidth;
            rectF.set(0.0f, f5, measuredWidth, f6);
            canvas.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), paint2);
            rectF.set(bm.M(1.0f) + measuredWidth, f5, ps9.v(1.0f, measuredWidth, measuredWidth), f6);
            canvas.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), paint2);
            i++;
            f2 = f2;
        }
        float f7 = f2;
        canvas.restore();
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), bm.M(4.0f), this.d);
        canvas.translate(0.0f, getMeasuredHeight() - bm.M(4.0f));
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), bm.M(4.0f), this.e);
        canvas.restore();
        float measuredHeight = ((getMeasuredHeight() - bm.M(21.0f)) * f4) + bm.M(f7);
        RectF rectF2 = bm.P;
        rectF2.set(getMeasuredWidth() - bm.M(f7), measuredHeight, getMeasuredWidth(), bm.M(15.0f) + measuredHeight);
        canvas.drawRoundRect(rectF2, bm.M(1.5f), bm.M(1.5f), paint);
        float centerY = rectF2.centerY();
        float M3 = bm.M(0.5f) + measuredWidth;
        rectF2.set(M3 - bm.M(8.0f), centerY - bm.M(f7), M3 + bm.M(8.0f), centerY + bm.M(f7));
        canvas.drawRoundRect(rectF2, bm.M(f7), bm.M(f7), paint);
        float f8 = this.f + 0.016f;
        this.f = f8;
        if (f8 > 1.0f) {
            this.h = this.n;
            float abs = Math.abs(this.a.nextInt() % 1001) / 1000.0f;
            this.n = abs;
            if (abs > this.h) {
                f = abs + 0.3f;
                this.n = f;
            } else {
                f = abs - 0.3f;
                this.n = f;
            }
            this.n = Math.max(0.0f, Math.min(1.0f, f));
            this.f = 0.0f;
        }
        invalidate();
    }

    @Override // vxb
    public final void updateColors() {
        try {
            Paint paint = this.b;
            int i = cyb.ag;
            paint.setColor(hp2.o(cyb.v0(null, i, false), 76));
            this.c.setColor(cyb.v0(null, i, false));
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
