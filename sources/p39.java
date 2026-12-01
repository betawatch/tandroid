// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class p39 extends tb9 {
    public yz2 f3;
    public c49 g3;

    @Override // tb9, android.view.ViewGroup, android.view.View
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
        yz2 yz2Var = this.f3;
        if (yz2Var != null) {
            yz2Var.x(canvas2);
        }
        super.dispatchDraw(canvas2);
        c49 c49Var = this.g3;
        if (c49Var != null) {
            c49Var.x(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}
