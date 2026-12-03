// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class jgb extends nn7 {
    private final Path O;
    public final /* synthetic */ nhb P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jgb(nhb nhbVar, Activity activity, w73 w73Var, qm0 qm0Var) {
        super(activity, w73Var, qm0Var);
        this.P = nhbVar;
        this.O = new Path();
    }

    @Override // nn7
    public final void a(um0 um0Var, Canvas canvas, RectF rectF, float f) {
        if (canvas.isHardwareAccelerated()) {
            canvas.save();
            this.O.rewind();
            this.O.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.clipPath(this.O);
            canvas.translate(0.0f, 0.0f);
            um0Var.b(canvas, true);
            canvas.restore();
        }
    }
}
