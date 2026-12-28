// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hz0 extends FrameLayout implements vz0 {
    public final vz0 a;

    public hz0(vz0 vz0Var) {
        super(vz0Var.getContext());
        this.a = vz0Var;
    }

    @Override // vz0
    public RectF getRect() {
        return this.a.getRect();
    }

    @Override // vz0
    public void setDrawingFromOverlay(boolean z) {
        this.a.setDrawingFromOverlay(z);
    }

    @Override // vz0
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        return this.a.y(canvas, rectF, f, rectF2, f2);
    }
}
