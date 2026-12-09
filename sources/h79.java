// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class h79 extends hf9 {
    public b13 g3;
    public u79 h3;

    @Override // hf9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        if (this.h3 != null) {
            canvas2 = canvas;
            i = canvas2.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        } else {
            canvas2 = canvas;
            i = -1;
        }
        b13 b13Var = this.g3;
        if (b13Var != null) {
            b13Var.x(canvas2);
        }
        super.dispatchDraw(canvas2);
        u79 u79Var = this.h3;
        if (u79Var != null) {
            u79Var.x(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}
