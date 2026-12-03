// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class r6b extends r7b {
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (getTranslationY() != 0.0f) {
            canvas.drawColor(wtb.w0(null, wtb.d6, false));
        }
        super.onDraw(canvas);
    }
}
