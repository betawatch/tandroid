// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gz9 extends in0 {
    public final RectF m0;

    public gz9(hz9 hz9Var) {
        super(hz9Var, hz9Var, hz9Var);
        this.m0 = new RectF();
    }

    @Override // in0, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Rect rect = this.V.m;
        if (rect.isEmpty() || this.c == 0) {
            return;
        }
        RectF rectF = this.m0;
        rectF.set(rect);
        canvas.save();
        canvas.clipPath(m());
        u79.c(canvas, rectF, 0.0f, this.c / 255.0f);
        canvas.restore();
    }
}
