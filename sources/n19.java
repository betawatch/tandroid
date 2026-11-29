// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class n19 extends u99 {
    public a03 f3;
    public a29 g3;

    @Override // u99, android.view.ViewGroup, android.view.View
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
        a03 a03Var = this.f3;
        if (a03Var != null) {
            a03Var.x(canvas2);
        }
        super.dispatchDraw(canvas2);
        a29 a29Var = this.g3;
        if (a29Var != null) {
            a29Var.x(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}
