// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class ig9 extends gg9 {
    public boolean g3;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gg9
    public final void P0(Canvas canvas, RectF rectF, long j) {
        super.P0(canvas, rectF, j);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof hg9) {
                float x = childAt.getX();
                float y = childAt.getY();
                if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                    canvas.save();
                    canvas.translate(x, y);
                    xcb xcbVar = (xcb) ((hg9) childAt);
                    if (xcbVar.M) {
                        xcbVar.b(canvas, this);
                    }
                    canvas.restore();
                }
            }
        }
    }

    @Override // gg9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.g3 = false;
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof hg9) {
                hg9 hg9Var = (hg9) getChildAt(i);
                canvas.save();
                canvas.translate(hg9Var.getX(), hg9Var.getY());
                xcb xcbVar = (xcb) hg9Var;
                if (xcbVar.M) {
                    xcbVar.b(canvas, this);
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
