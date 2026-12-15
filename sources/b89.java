// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class b89 extends dg9 {
    public l13 g3;
    public o89 h3;

    @Override // dg9, android.view.ViewGroup, android.view.View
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
        l13 l13Var = this.g3;
        if (l13Var != null) {
            l13Var.x(canvas2);
        }
        super.dispatchDraw(canvas2);
        o89 o89Var = this.h3;
        if (o89Var != null) {
            o89Var.x(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}
