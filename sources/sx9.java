// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class sx9 extends hm0 {
    public final RectF j0;

    public sx9(tx9 tx9Var) {
        super(tx9Var, tx9Var, tx9Var);
        this.j0 = new RectF();
    }

    @Override // hm0, android.graphics.drawable.Drawable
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
        y59.c(canvas, rectF, 0.0f, this.c / 255.0f);
        canvas.restore();
    }
}
