// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class et1 extends um8 {
    @Override // um8
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f > 0.0f) {
            ViewGroup viewGroup = this.e;
            if (viewGroup instanceof yd2) {
                yd2 yd2Var = (yd2) viewGroup;
                int max = (int) Math.max(f4, f3);
                int min = (int) Math.min(f5, yd2Var.getMeasuredHeight() + f3);
                RectF rectF = bm.P;
                rectF.set(f2, max, yd2Var.getMeasuredWidth() + f2, min);
                canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
                canvas.translate(f2, f3 + yd2Var.getPaddingTop());
                yd2Var.ec = true;
                yd2Var.i1(canvas);
                if (yd2Var.M3() && yd2Var.getCurrentMessagesGroup() == null) {
                    yd2Var.y1(1.0f, canvas, false);
                }
                yd2Var.ec = false;
                canvas.restore();
            }
        }
    }
}
