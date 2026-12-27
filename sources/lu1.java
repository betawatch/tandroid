// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lu1 extends yt8 {
    @Override // yt8
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f > 0.0f) {
            ViewGroup viewGroup = this.e;
            if (viewGroup instanceof vf2) {
                vf2 vf2Var = (vf2) viewGroup;
                int max = (int) Math.max(f4, f3);
                int min = (int) Math.min(f5, vf2Var.getMeasuredHeight() + f3);
                RectF rectF = an.P;
                rectF.set(f2, max, vf2Var.getMeasuredWidth() + f2, min);
                canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
                canvas.translate(f2, f3 + vf2Var.getPaddingTop());
                vf2Var.lc = true;
                vf2Var.l1(canvas);
                if (vf2Var.Z3() && vf2Var.getCurrentMessagesGroup() == null) {
                    vf2Var.C1(1.0f, canvas, false);
                }
                vf2Var.lc = false;
                canvas.restore();
            }
        }
    }
}
