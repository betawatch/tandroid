// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class ta9 extends ra9 {
    public boolean f3;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ra9
    public final void M0(Canvas canvas, RectF rectF, long j) {
        super.M0(canvas, rectF, j);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof sa9) {
                float x = childAt.getX();
                float y = childAt.getY();
                if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                    canvas.save();
                    canvas.translate(x, y);
                    s6b s6bVar = (s6b) ((sa9) childAt);
                    if (s6bVar.M) {
                        s6bVar.b(canvas, this);
                    }
                    canvas.restore();
                }
            }
        }
    }

    @Override // ra9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.f3 = false;
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof sa9) {
                sa9 sa9Var = (sa9) getChildAt(i);
                canvas.save();
                canvas.translate(sa9Var.getX(), sa9Var.getY());
                s6b s6bVar = (s6b) sa9Var;
                if (s6bVar.M) {
                    s6bVar.b(canvas, this);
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
