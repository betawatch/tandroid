// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class js1 extends ri8 {
    @Override // ri8
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f > 0.0f) {
            ViewGroup viewGroup = this.e;
            if (viewGroup instanceof yc2) {
                yc2 yc2Var = (yc2) viewGroup;
                int max = (int) Math.max(f4, f3);
                int min = (int) Math.min(f5, yc2Var.getMeasuredHeight() + f3);
                RectF rectF = gl.P;
                rectF.set(f2, max, yc2Var.getMeasuredWidth() + f2, min);
                canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
                canvas.translate(f2, f3 + yc2Var.getPaddingTop());
                yc2Var.Zb = true;
                yc2Var.j1(canvas);
                if (yc2Var.I3() && yc2Var.getCurrentMessagesGroup() == null) {
                    yc2Var.A1(1.0f, canvas, false);
                }
                yc2Var.Zb = false;
                canvas.restore();
            }
        }
    }
}
