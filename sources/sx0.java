// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
