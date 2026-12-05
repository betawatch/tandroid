// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qy0 extends FrameLayout implements dz0 {
    public final dz0 a;

    public qy0(dz0 dz0Var) {
        super(dz0Var.getContext());
        this.a = dz0Var;
    }

    @Override // dz0
    public RectF getRect() {
        return this.a.getRect();
    }

    @Override // dz0
    public void setDrawingFromOverlay(boolean z) {
        this.a.setDrawingFromOverlay(z);
    }

    @Override // dz0
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        return this.a.y(canvas, rectF, f, rectF2, f2);
    }
}
