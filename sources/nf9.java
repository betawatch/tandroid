// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nf9 extends pn9 {
    public j33 i3;
    public ag9 j3;

    @Override // pn9, android.view.ViewGroup, android.view.View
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
        j33 j33Var = this.i3;
        if (j33Var != null) {
            j33Var.x(canvas2);
        }
        super.dispatchDraw(canvas2);
        ag9 ag9Var = this.j3;
        if (ag9Var != null) {
            ag9Var.x(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}
