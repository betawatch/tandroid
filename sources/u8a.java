// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class u8a extends eo0 {
    public final RectF m0;

    public u8a(v8a v8aVar) {
        super(v8aVar, v8aVar, v8aVar);
        this.m0 = new RectF();
    }

    @Override // eo0, android.graphics.drawable.Drawable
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
        ug9.c(canvas, rectF, 0.0f, this.c / 255.0f);
        canvas.restore();
    }
}
