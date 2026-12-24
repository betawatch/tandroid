// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class rcb extends adb {
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (getTranslationY() != 0.0f) {
            canvas.drawColor(p0c.v0(null, p0c.X5, false));
        }
        super.onDraw(canvas);
    }
}
