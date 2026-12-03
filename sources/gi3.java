// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class gi3 extends cm {
    @Override // cm, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(ol.M(-2.0f), ol.M(1.0f));
        super.draw(canvas);
        canvas.restore();
    }
}
