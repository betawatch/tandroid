// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
