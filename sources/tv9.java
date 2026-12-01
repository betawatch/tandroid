// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class tv9 extends ul0 {
    public final RectF j0;

    public tv9(uv9 uv9Var) {
        super(uv9Var, uv9Var, uv9Var);
        this.j0 = new RectF();
    }

    @Override // ul0, android.graphics.drawable.Drawable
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
        w39.c(canvas, rectF, 0.0f, this.c / 255.0f);
        canvas.restore();
    }
}
