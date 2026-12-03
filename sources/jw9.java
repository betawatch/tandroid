// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jw9 extends gm0 {
    public final RectF j0;

    public jw9(kw9 kw9Var) {
        super(kw9Var, kw9Var, kw9Var);
        this.j0 = new RectF();
    }

    @Override // gm0, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Rect rect = this.S.m;
        if (rect.isEmpty() || this.c == 0) {
            return;
        }
        RectF rectF = this.j0;
        rectF.set(rect);
        canvas.save();
        canvas.clipPath(m());
        n49.c(canvas, rectF, 0.0f, this.c / 255.0f);
        canvas.restore();
    }
}
