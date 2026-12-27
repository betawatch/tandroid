// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class qo9 extends oo9 {
    public boolean i3;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // oo9
    public final void Q0(Canvas canvas, RectF rectF, long j) {
        super.Q0(canvas, rectF, j);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof po9) {
                float x = childAt.getX();
                float y = childAt.getY();
                if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                    canvas.save();
                    canvas.translate(x, y);
                    fmb fmbVar = (fmb) ((po9) childAt);
                    if (fmbVar.P) {
                        fmbVar.b(canvas, this);
                    }
                    canvas.restore();
                }
            }
        }
    }

    @Override // oo9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.i3 = false;
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof po9) {
                po9 po9Var = (po9) getChildAt(i);
                canvas.save();
                canvas.translate(po9Var.getX(), po9Var.getY());
                fmb fmbVar = (fmb) po9Var;
                if (fmbVar.P) {
                    fmbVar.b(canvas, this);
                }
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.i3) {
            return;
        }
        super.invalidate();
        this.i3 = true;
    }
}
