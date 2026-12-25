// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class b8a extends ho0 {
    public final RectF m0;

    public b8a(c8a c8aVar) {
        super(c8aVar, c8aVar, c8aVar);
        this.m0 = new RectF();
    }

    @Override // ho0, android.graphics.drawable.Drawable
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
        zf9.c(canvas, rectF, 0.0f, this.c / 255.0f);
        canvas.restore();
    }
}
