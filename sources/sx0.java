// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class sx0 extends FrameLayout implements fy0 {
    public final fy0 a;

    public sx0(fy0 fy0Var) {
        super(fy0Var.getContext());
        this.a = fy0Var;
    }

    @Override // fy0
    public RectF getRect() {
        return this.a.getRect();
    }

    @Override // fy0
    public void setDrawingFromOverlay(boolean z) {
        this.a.setDrawingFromOverlay(z);
    }

    @Override // fy0
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        return this.a.y(canvas, rectF, f, rectF2, f2);
    }
}
