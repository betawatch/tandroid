// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class m01 extends FrameLayout implements a11 {
    public final a11 a;

    public m01(a11 a11Var) {
        super(a11Var.getContext());
        this.a = a11Var;
    }

    @Override // a11
    public RectF getRect() {
        return this.a.getRect();
    }

    @Override // a11
    public void setDrawingFromOverlay(boolean z) {
        this.a.setDrawingFromOverlay(z);
    }

    @Override // a11
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        return this.a.y(canvas, rectF, f, rectF2, f2);
    }
}
