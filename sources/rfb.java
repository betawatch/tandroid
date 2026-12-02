// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class rfb extends ym7 {
    private final Path O;
    public final /* synthetic */ vgb P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rfb(vgb vgbVar, Activity activity, d73 d73Var, em0 em0Var) {
        super(activity, d73Var, em0Var);
        this.P = vgbVar;
        this.O = new Path();
    }

    @Override // ym7
    public final void a(im0 im0Var, Canvas canvas, RectF rectF, float f) {
        if (canvas.isHardwareAccelerated()) {
            canvas.save();
            this.O.rewind();
            this.O.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.clipPath(this.O);
            canvas.translate(0.0f, 0.0f);
            im0Var.b(canvas, true);
            canvas.restore();
        }
    }
}
