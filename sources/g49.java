// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class g49 extends lc9 {
    public r03 f3;
    public v49 g3;

    @Override // lc9, android.view.ViewGroup, android.view.View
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
        r03 r03Var = this.f3;
        if (r03Var != null) {
            r03Var.x(canvas2);
        }
        super.dispatchDraw(canvas2);
        v49 v49Var = this.g3;
        if (v49Var != null) {
            v49Var.x(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}
