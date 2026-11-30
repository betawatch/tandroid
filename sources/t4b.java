// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class t4b extends t5b {
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (getTranslationY() != 0.0f) {
            canvas.drawColor(xrb.w0(null, xrb.d6, false));
        }
        super.onDraw(canvas);
    }
}
