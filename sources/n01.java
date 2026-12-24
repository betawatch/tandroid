// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class n01 extends FrameLayout implements b11 {
    public final b11 a;

    public n01(b11 b11Var) {
        super(b11Var.getContext());
        this.a = b11Var;
    }

    @Override // b11
    public RectF getRect() {
        return this.a.getRect();
    }

    @Override // b11
    public void setDrawingFromOverlay(boolean z) {
        this.a.setDrawingFromOverlay(z);
    }

    @Override // b11
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        return this.a.y(canvas, rectF, f, rectF2, f2);
    }
}
