// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class oz0 extends FrameLayout implements b01 {
    public final b01 a;

    public oz0(b01 b01Var) {
        super(b01Var.getContext());
        this.a = b01Var;
    }

    @Override // b01
    public RectF getRect() {
        return this.a.getRect();
    }

    @Override // b01
    public void setDrawingFromOverlay(boolean z) {
        this.a.setDrawingFromOverlay(z);
    }

    @Override // b01
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        return this.a.y(canvas, rectF, f, rectF2, f2);
    }
}
