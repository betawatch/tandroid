// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class odb extends rl7 {
    private final Path O;
    public final /* synthetic */ seb P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public odb(seb sebVar, Activity activity, f73 f73Var, tm0 tm0Var) {
        super(activity, f73Var, tm0Var);
        this.P = sebVar;
        this.O = new Path();
    }

    @Override // rl7
    public final void a(xm0 xm0Var, Canvas canvas, RectF rectF, float f) {
        if (canvas.isHardwareAccelerated()) {
            canvas.save();
            this.O.rewind();
            this.O.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.clipPath(this.O);
            canvas.translate(0.0f, 0.0f);
            xm0Var.b(canvas, true);
            canvas.restore();
        }
    }
}
