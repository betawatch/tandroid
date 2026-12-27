// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ng9 extends oo9 {
    public k33 i3;
    public bh9 j3;

    @Override // oo9, android.view.ViewGroup, android.view.View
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
        k33 k33Var = this.i3;
        if (k33Var != null) {
            k33Var.x(canvas2);
        }
        super.dispatchDraw(canvas2);
        bh9 bh9Var = this.j3;
        if (bh9Var != null) {
            bh9Var.x(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}
