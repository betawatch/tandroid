// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class n7a extends hn0 {
    public final RectF o0;

    public n7a(o7a o7aVar) {
        super(o7aVar, o7aVar, o7aVar);
        this.o0 = new RectF();
    }

    @Override // hn0, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Rect rect = this.W.m;
        if (rect.isEmpty() || this.c == 0) {
            return;
        }
        RectF rectF = this.o0;
        rectF.set(rect);
        canvas.save();
        canvas.clipPath(m());
        ff9.c(canvas, rectF, 0.0f, this.c / 255.0f);
        canvas.restore();
    }
}
