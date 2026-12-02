// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class uv9 extends ul0 {
    public final RectF j0;

    public uv9(vv9 vv9Var) {
        super(vv9Var, vv9Var, vv9Var);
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
        x39.c(canvas, rectF, 0.0f, this.c / 255.0f);
        canvas.restore();
    }
}
