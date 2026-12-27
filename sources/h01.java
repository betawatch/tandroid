// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class h01 extends FrameLayout implements v01 {
    public final v01 a;

    public h01(v01 v01Var) {
        super(v01Var.getContext());
        this.a = v01Var;
    }

    @Override // v01
    public RectF getRect() {
        return this.a.getRect();
    }

    @Override // v01
    public void setDrawingFromOverlay(boolean z) {
        this.a.setDrawingFromOverlay(z);
    }

    @Override // v01
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        return this.a.y(canvas, rectF, f, rectF2, f2);
    }
}
