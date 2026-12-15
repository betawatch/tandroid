// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ht8 extends ms {
    public b5b e;
    public Paint f;
    public float h;

    @Override // ms, android.view.View
    public final void draw(Canvas canvas) {
        int M = bm.M(10.0f);
        b5b b5bVar = this.e;
        b5bVar.c.set(bm.M(5.0f), bm.M(5.0f), getMeasuredWidth() - bm.M(5.0f), getMeasuredHeight() - bm.M(5.0f));
        float f = -M;
        b5bVar.a.set(f, f, getWidth() + M, getHeight() + M);
        canvas.save();
        float f2 = 1.0f - this.h;
        canvas.scale(f2, f2, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        b5bVar.d(canvas);
        canvas.restore();
        invalidate();
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, bm.M(18.0f), bm.M(18.0f), this.f);
        super.draw(canvas);
    }
}
