// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class h99 extends ch9 {
    public r03 i3;
    public v99 j3;

    @Override // ch9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        if (this.j3 != null) {
            canvas2 = canvas;
            i = canvas2.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        } else {
            canvas2 = canvas;
            i = -1;
        }
        r03 r03Var = this.i3;
        if (r03Var != null) {
            r03Var.x(canvas2);
        }
        super.dispatchDraw(canvas2);
        v99 v99Var = this.j3;
        if (v99Var != null) {
            v99Var.x(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}
