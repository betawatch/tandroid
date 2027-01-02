// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ry0 extends FrameLayout implements fz0 {
    public final fz0 a;

    public ry0(fz0 fz0Var) {
        super(fz0Var.getContext());
        this.a = fz0Var;
    }

    @Override // fz0
    public RectF getRect() {
        return this.a.getRect();
    }

    @Override // fz0
    public void setDrawingFromOverlay(boolean z) {
        this.a.setDrawingFromOverlay(z);
    }

    @Override // fz0
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        return this.a.y(canvas, rectF, f, rectF2, f2);
    }
}
