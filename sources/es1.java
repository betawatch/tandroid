// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class es1 extends mj8 {
    @Override // mj8
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f > 0.0f) {
            ViewGroup viewGroup = this.e;
            if (viewGroup instanceof hc2) {
                hc2 hc2Var = (hc2) viewGroup;
                int max = (int) Math.max(f4, f3);
                int min = (int) Math.min(f5, hc2Var.getMeasuredHeight() + f3);
                RectF rectF = pm.P;
                rectF.set(f2, max, hc2Var.getMeasuredWidth() + f2, min);
                canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
                canvas.translate(f2, f3 + hc2Var.getPaddingTop());
                hc2Var.zc = true;
                hc2Var.l1(canvas);
                if (hc2Var.c4() && hc2Var.getCurrentMessagesGroup() == null) {
                    hc2Var.D1(1.0f, canvas, false);
                }
                hc2Var.zc = false;
                canvas.restore();
            }
        }
    }
}
