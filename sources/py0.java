// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class py0 extends FrameLayout implements cz0 {
    public final cz0 a;

    public py0(cz0 cz0Var) {
        super(cz0Var.getContext());
        this.a = cz0Var;
    }

    @Override // cz0
    public RectF getRect() {
        return this.a.getRect();
    }

    @Override // cz0
    public void setDrawingFromOverlay(boolean z) {
        this.a.setDrawingFromOverlay(z);
    }

    @Override // cz0
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        return this.a.y(canvas, rectF, f, rectF2, f2);
    }
}
