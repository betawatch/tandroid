// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class jf9 extends hf9 {
    public boolean g3;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // hf9
    public final void O0(Canvas canvas, RectF rectF, long j) {
        super.O0(canvas, rectF, j);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof if9) {
                float x = childAt.getX();
                float y = childAt.getY();
                if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                    canvas.save();
                    canvas.translate(x, y);
                    ibb ibbVar = (ibb) ((if9) childAt);
                    if (ibbVar.M) {
                        ibbVar.b(canvas, this);
                    }
                    canvas.restore();
                }
            }
        }
    }

    @Override // hf9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.g3 = false;
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof if9) {
                if9 if9Var = (if9) getChildAt(i);
                canvas.save();
                canvas.translate(if9Var.getX(), if9Var.getY());
                ibb ibbVar = (ibb) if9Var;
                if (ibbVar.M) {
                    ibbVar.b(canvas, this);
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
