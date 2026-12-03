// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class oc9 extends lc9 {
    public boolean f3;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lc9
    public final void N0(Canvas canvas, RectF rectF, long j) {
        super.N0(canvas, rectF, j);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof nc9) {
                float x = childAt.getX();
                float y = childAt.getY();
                if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                    canvas.save();
                    canvas.translate(x, y);
                    q8b q8bVar = (q8b) ((nc9) childAt);
                    if (q8bVar.M) {
                        q8bVar.b(canvas, this);
                    }
                    canvas.restore();
                }
            }
        }
    }

    @Override // lc9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.f3 = false;
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof nc9) {
                nc9 nc9Var = (nc9) getChildAt(i);
                canvas.save();
                canvas.translate(nc9Var.getX(), nc9Var.getY());
                q8b q8bVar = (q8b) nc9Var;
                if (q8bVar.M) {
                    q8bVar.b(canvas, this);
                }
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.f3) {
            return;
        }
        super.invalidate();
        this.f3 = true;
    }
}
