// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ry0 extends FrameLayout implements ez0 {
    public final ez0 a;

    public ry0(ez0 ez0Var) {
        super(ez0Var.getContext());
        this.a = ez0Var;
    }

    @Override // ez0
    public RectF getRect() {
        return this.a.getRect();
    }

    @Override // ez0
    public void setDrawingFromOverlay(boolean z) {
        this.a.setDrawingFromOverlay(z);
    }

    @Override // ez0
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        return this.a.y(canvas, rectF, f, rectF2, f2);
    }
}
