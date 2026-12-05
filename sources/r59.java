// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class r59 extends td9 {
    public r03 f3;
    public f69 g3;

    @Override // td9, android.view.ViewGroup, android.view.View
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
        f69 f69Var = this.g3;
        if (f69Var != null) {
            f69Var.x(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}
