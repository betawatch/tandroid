// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class f8b extends f9b {
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (getTranslationY() != 0.0f) {
            canvas.drawColor(lvb.w0(null, lvb.d6, false));
        }
        super.onDraw(canvas);
    }
}
