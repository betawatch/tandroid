// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class az0 extends FrameLayout implements nz0 {
    public final nz0 a;

    public az0(nz0 nz0Var) {
        super(nz0Var.getContext());
        this.a = nz0Var;
    }

    @Override // nz0
    public RectF getRect() {
        return this.a.getRect();
    }

    @Override // nz0
    public void setDrawingFromOverlay(boolean z) {
        this.a.setDrawingFromOverlay(z);
    }

    @Override // nz0
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        return this.a.y(canvas, rectF, f, rectF2, f2);
    }
}
