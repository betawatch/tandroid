// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class b9a extends io0 {
    public final RectF m0;

    public b9a(c9a c9aVar) {
        super(c9aVar, c9aVar, c9aVar);
        this.m0 = new RectF();
    }

    @Override // io0, android.graphics.drawable.Drawable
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
        zg9.c(canvas, rectF, 0.0f, this.c / 255.0f);
        canvas.restore();
    }
}
