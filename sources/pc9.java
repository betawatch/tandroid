// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class pc9 extends mc9 {
    public boolean f3;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mc9
    public final void N0(Canvas canvas, RectF rectF, long j) {
        super.N0(canvas, rectF, j);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof oc9) {
                float x = childAt.getX();
                float y = childAt.getY();
                if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                    canvas.save();
                    canvas.translate(x, y);
                    r8b r8bVar = (r8b) ((oc9) childAt);
                    if (r8bVar.M) {
                        r8bVar.b(canvas, this);
                    }
                    canvas.restore();
                }
            }
        }
    }

    @Override // mc9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.f3 = false;
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof oc9) {
                oc9 oc9Var = (oc9) getChildAt(i);
                canvas.save();
                canvas.translate(oc9Var.getX(), oc9Var.getY());
                r8b r8bVar = (r8b) oc9Var;
                if (r8bVar.M) {
                    r8bVar.b(canvas, this);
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
