// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class py0 extends FrameLayout implements cz0 {
    public final cz0 a;

    public py0(cz0 cz0Var) {
        super(cz0Var.getContext());
        this.a = cz0Var;
    }

    @Override // cz0
    public RectF getRect() {
        return this.a.getRect();
    }

    @Override // cz0
    public void setDrawingFromOverlay(boolean z) {
        this.a.setDrawingFromOverlay(z);
    }

    @Override // cz0
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        return this.a.y(canvas, rectF, f, rectF2, f2);
    }
}
