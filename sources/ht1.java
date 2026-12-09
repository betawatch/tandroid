// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ht1 extends em8 {
    @Override // em8
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f > 0.0f) {
            ViewGroup viewGroup = this.e;
            if (viewGroup instanceof vd2) {
                vd2 vd2Var = (vd2) viewGroup;
                int max = (int) Math.max(f4, f3);
                int min = (int) Math.min(f5, vd2Var.getMeasuredHeight() + f3);
                RectF rectF = bm.P;
                rectF.set(f2, max, vd2Var.getMeasuredWidth() + f2, min);
                canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
                canvas.translate(f2, f3 + vd2Var.getPaddingTop());
                vd2Var.bc = true;
                vd2Var.i1(canvas);
                if (vd2Var.G3() && vd2Var.getCurrentMessagesGroup() == null) {
                    vd2Var.z1(1.0f, canvas, false);
                }
                vd2Var.bc = false;
                canvas.restore();
            }
        }
    }
}
