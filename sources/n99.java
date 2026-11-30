// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class n99 extends l99 {
    public boolean f3;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // l99
    public final void M0(Canvas canvas, RectF rectF, long j) {
        super.M0(canvas, rectF, j);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof m99) {
                float x = childAt.getX();
                float y = childAt.getY();
                if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                    canvas.save();
                    canvas.translate(x, y);
                    m5b m5bVar = (m5b) ((m99) childAt);
                    if (m5bVar.M) {
                        m5bVar.b(canvas, this);
                    }
                    canvas.restore();
                }
            }
        }
    }

    @Override // l99, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.f3 = false;
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof m99) {
                m99 m99Var = (m99) getChildAt(i);
                canvas.save();
                canvas.translate(m99Var.getX(), m99Var.getY());
                m5b m5bVar = (m5b) m99Var;
                if (m5bVar.M) {
                    m5bVar.b(canvas, this);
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
