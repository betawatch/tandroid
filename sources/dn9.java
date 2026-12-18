// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class dn9 extends bn9 {
    public boolean j3;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bn9
    public final void P0(Canvas canvas, RectF rectF, long j) {
        super.P0(canvas, rectF, j);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof cn9) {
                float x = childAt.getX();
                float y = childAt.getY();
                if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                    canvas.save();
                    canvas.translate(x, y);
                    pkb pkbVar = (pkb) ((cn9) childAt);
                    if (pkbVar.P) {
                        pkbVar.b(canvas, this);
                    }
                    canvas.restore();
                }
            }
        }
    }

    @Override // bn9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.j3 = false;
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof cn9) {
                cn9 cn9Var = (cn9) getChildAt(i);
                canvas.save();
                canvas.translate(cn9Var.getX(), cn9Var.getY());
                pkb pkbVar = (pkb) cn9Var;
                if (pkbVar.P) {
                    pkbVar.b(canvas, this);
                }
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.j3) {
            return;
        }
        super.invalidate();
        this.j3 = true;
    }
}
