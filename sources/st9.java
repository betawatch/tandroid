// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class st9 extends jm0 {
    public final RectF j0;

    public st9(tt9 tt9Var) {
        super(tt9Var, tt9Var, tt9Var);
        this.j0 = new RectF();
    }

    @Override // jm0, android.graphics.drawable.Drawable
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
        u19.c(canvas, rectF, 0.0f, this.c / 255.0f);
        canvas.restore();
    }
}
