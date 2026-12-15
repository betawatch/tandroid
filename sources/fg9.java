// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class fg9 extends dg9 {
    public boolean g3;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dg9
    public final void P0(Canvas canvas, RectF rectF, long j) {
        super.P0(canvas, rectF, j);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof eg9) {
                float x = childAt.getX();
                float y = childAt.getY();
                if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                    canvas.save();
                    canvas.translate(x, y);
                    ucb ucbVar = (ucb) ((eg9) childAt);
                    if (ucbVar.M) {
                        ucbVar.b(canvas, this);
                    }
                    canvas.restore();
                }
            }
        }
    }

    @Override // dg9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.g3 = false;
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof eg9) {
                eg9 eg9Var = (eg9) getChildAt(i);
                canvas.save();
                canvas.translate(eg9Var.getX(), eg9Var.getY());
                ucb ucbVar = (ucb) eg9Var;
                if (ucbVar.M) {
                    ucbVar.b(canvas, this);
                }
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.g3) {
            return;
        }
        super.invalidate();
        this.g3 = true;
    }
}
