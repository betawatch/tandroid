// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mu1 extends yu8 {
    @Override // yu8
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f > 0.0f) {
            ViewGroup viewGroup = this.e;
            if (viewGroup instanceof wf2) {
                wf2 wf2Var = (wf2) viewGroup;
                int max = (int) Math.max(f4, f3);
                int min = (int) Math.min(f5, wf2Var.getMeasuredHeight() + f3);
                RectF rectF = an.P;
                rectF.set(f2, max, wf2Var.getMeasuredWidth() + f2, min);
                canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
                canvas.translate(f2, f3 + wf2Var.getPaddingTop());
                wf2Var.lc = true;
                wf2Var.l1(canvas);
                if (wf2Var.Z3() && wf2Var.getCurrentMessagesGroup() == null) {
                    wf2Var.C1(1.0f, canvas, false);
                }
                wf2Var.lc = false;
                canvas.restore();
            }
        }
    }
}
