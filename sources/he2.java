// default package

import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class he2 extends c99 {
    public float q1;
    public long r1;

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        long min = Math.min(16L, System.currentTimeMillis() - this.r1);
        this.r1 = System.currentTimeMillis();
        RectF rectF = pm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.saveLayerAlpha(rectF, (int) (this.q1 * 255.0f), 31);
        super.draw(canvas);
        canvas.restore();
        if (!isEnabled()) {
            float f = this.q1;
            if (f != 0.0f) {
                this.q1 = vp1.v(min, 150.0f, f, 0.0f);
                invalidate();
                if (this.q1 == 0.0f) {
                    setVisibility(8);
                    return;
                }
                return;
            }
        }
        if (isEnabled()) {
            float f2 = this.q1;
            if (f2 != 1.0f) {
                this.q1 = dd8.d(min, 150.0f, f2, 1.0f);
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        if (i != 8 || this.q1 == 0.0f) {
            return;
        }
        this.q1 = 0.0f;
    }
}
