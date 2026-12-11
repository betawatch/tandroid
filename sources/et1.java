// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class et1 extends ul8 {
    @Override // ul8
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f > 0.0f) {
            ViewGroup viewGroup = this.e;
            if (viewGroup instanceof td2) {
                td2 td2Var = (td2) viewGroup;
                int max = (int) Math.max(f4, f3);
                int min = (int) Math.min(f5, td2Var.getMeasuredHeight() + f3);
                RectF rectF = am.P;
                rectF.set(f2, max, td2Var.getMeasuredWidth() + f2, min);
                canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
                canvas.translate(f2, f3 + td2Var.getPaddingTop());
                td2Var.bc = true;
                td2Var.k1(canvas);
                if (td2Var.K3() && td2Var.getCurrentMessagesGroup() == null) {
                    td2Var.B1(1.0f, canvas, false);
                }
                td2Var.bc = false;
                canvas.restore();
            }
        }
    }
}
