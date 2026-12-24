// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class u1a extends qm0 {
    public final RectF j0;

    public u1a(v1a v1aVar) {
        super(v1aVar, v1aVar, v1aVar);
        this.j0 = new RectF();
    }

    @Override // qm0, android.graphics.drawable.Drawable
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
        ga9.c(canvas, rectF, 0.0f, this.c / 255.0f);
        canvas.restore();
    }
}
