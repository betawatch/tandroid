// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class rn9 extends pn9 {
    public boolean i3;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pn9
    public final void Q0(Canvas canvas, RectF rectF, long j) {
        super.Q0(canvas, rectF, j);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof qn9) {
                float x = childAt.getX();
                float y = childAt.getY();
                if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                    canvas.save();
                    canvas.translate(x, y);
                    glb glbVar = (glb) ((qn9) childAt);
                    if (glbVar.P) {
                        glbVar.b(canvas, this);
                    }
                    canvas.restore();
                }
            }
        }
    }

    @Override // pn9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.i3 = false;
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof qn9) {
                qn9 qn9Var = (qn9) getChildAt(i);
                canvas.save();
                canvas.translate(qn9Var.getX(), qn9Var.getY());
                glb glbVar = (glb) qn9Var;
                if (glbVar.P) {
                    glbVar.b(canvas, this);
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
