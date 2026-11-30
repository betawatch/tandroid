// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class m29 extends ra9 {
    public fz2 f3;
    public z29 g3;

    @Override // ra9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        if (this.g3 != null) {
            canvas2 = canvas;
            i = canvas2.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        } else {
            canvas2 = canvas;
            i = -1;
        }
        fz2 fz2Var = this.f3;
        if (fz2Var != null) {
            fz2Var.x(canvas2);
        }
        super.dispatchDraw(canvas2);
        z29 z29Var = this.g3;
        if (z29Var != null) {
            z29Var.x(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}
