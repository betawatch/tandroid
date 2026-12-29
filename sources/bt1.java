// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bt1 extends go8 {
    @Override // go8
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        if (f > 0.0f) {
            ViewGroup viewGroup = this.e;
            if (viewGroup instanceof pd2) {
                pd2 pd2Var = (pd2) viewGroup;
                int max = (int) Math.max(f4, f3);
                int min = (int) Math.min(f5, pd2Var.getMeasuredHeight() + f3);
                RectF rectF = nm.P;
                rectF.set(f2, max, pd2Var.getMeasuredWidth() + f2, min);
                canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
                canvas.translate(f2, f3 + pd2Var.getPaddingTop());
                pd2Var.zc = true;
                pd2Var.l1(canvas);
                if (pd2Var.c4() && pd2Var.getCurrentMessagesGroup() == null) {
                    pd2Var.D1(1.0f, canvas, false);
                }
                pd2Var.zc = false;
                canvas.restore();
            }
        }
    }
}
