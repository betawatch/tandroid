// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class f19 extends l99 {
    public ez2 f3;
    public s19 g3;

    @Override // l99, android.view.ViewGroup, android.view.View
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
        ez2 ez2Var = this.f3;
        if (ez2Var != null) {
            ez2Var.x(canvas2);
        }
        super.dispatchDraw(canvas2);
        s19 s19Var = this.g3;
        if (s19Var != null) {
            s19Var.x(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}
