// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class di9 extends bi9 {
    public boolean f3;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bi9
    public final void Q0(Canvas canvas, RectF rectF, long j) {
        super.Q0(canvas, rectF, j);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ci9) {
                float x = childAt.getX();
                float y = childAt.getY();
                if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                    canvas.save();
                    canvas.translate(x, y);
                    reb rebVar = (reb) ((ci9) childAt);
                    if (rebVar.M) {
                        rebVar.b(canvas, this);
                    }
                    canvas.restore();
                }
            }
        }
    }

    @Override // bi9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.f3 = false;
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof ci9) {
                ci9 ci9Var = (ci9) getChildAt(i);
                canvas.save();
                canvas.translate(ci9Var.getX(), ci9Var.getY());
                reb rebVar = (reb) ci9Var;
                if (rebVar.M) {
                    rebVar.b(canvas, this);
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
