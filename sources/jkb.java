// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class jkb extends vp7 {
    private final Path O;
    public final /* synthetic */ nlb P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jkb(nlb nlbVar, Activity activity, s83 s83Var, cn0 cn0Var) {
        super(activity, s83Var, cn0Var);
        this.P = nlbVar;
        this.O = new Path();
    }

    @Override // vp7
    public final void a(gn0 gn0Var, Canvas canvas, RectF rectF, float f) {
        if (canvas.isHardwareAccelerated()) {
            canvas.save();
            this.O.rewind();
            this.O.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.clipPath(this.O);
            canvas.translate(0.0f, 0.0f);
            gn0Var.b(canvas, true);
            canvas.restore();
        }
    }
}
