// default package

import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rf2 extends ne9 {
    public float q1;
    public long r1;

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        long min = Math.min(16L, System.currentTimeMillis() - this.r1);
        this.r1 = System.currentTimeMillis();
        RectF rectF = nm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.saveLayerAlpha(rectF, (int) (this.q1 * 255.0f), 31);
        super.draw(canvas);
        canvas.restore();
        if (!isEnabled()) {
            float f = this.q1;
            if (f != 0.0f) {
                this.q1 = oq1.v(min, 150.0f, f, 0.0f);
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
                this.q1 = zt6.B(min, 150.0f, f2, 1.0f);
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
