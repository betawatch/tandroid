// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class qkb extends yp7 {
    private final Path O;
    public final /* synthetic */ ulb P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qkb(ulb ulbVar, Activity activity, s83 s83Var, cn0 cn0Var) {
        super(activity, s83Var, cn0Var);
        this.P = ulbVar;
        this.O = new Path();
    }

    @Override // yp7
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
