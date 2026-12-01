// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class dy0 extends FrameLayout implements qy0 {
    public final qy0 a;

    public dy0(qy0 qy0Var) {
        super(qy0Var.getContext());
        this.a = qy0Var;
    }

    @Override // qy0
    public RectF getRect() {
        return this.a.getRect();
    }

    @Override // qy0
    public void setDrawingFromOverlay(boolean z) {
        this.a.setDrawingFromOverlay(z);
    }

    @Override // qy0
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        return this.a.y(canvas, rectF, f, rectF2, f2);
    }
}
