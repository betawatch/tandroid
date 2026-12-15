// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class b0a extends rm0 {
    public final RectF l0;

    public b0a(c0a c0aVar) {
        super(c0aVar, c0aVar, c0aVar);
        this.l0 = new RectF();
    }

    @Override // rm0, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Rect rect = this.T.m;
        if (rect.isEmpty() || this.c == 0) {
            return;
        }
        RectF rectF = this.l0;
        rectF.set(rect);
        canvas.save();
        canvas.clipPath(m());
        l89.c(canvas, rectF, 0.0f, this.c / 255.0f);
        canvas.restore();
    }
}
