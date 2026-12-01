// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
