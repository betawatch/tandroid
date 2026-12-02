// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class q39 extends ub9 {
    public yz2 f3;
    public f49 g3;

    @Override // ub9, android.view.ViewGroup, android.view.View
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
        f49 f49Var = this.g3;
        if (f49Var != null) {
            f49Var.x(canvas2);
            canvas2.restoreToCount(i);
        }
    }
}
