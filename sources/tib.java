// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class tib extends dq7 {
    private final Path R;
    public final /* synthetic */ xjb S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tib(xjb xjbVar, Activity activity, x73 x73Var, tn0 tn0Var) {
        super(activity, x73Var, tn0Var);
        this.S = xjbVar;
        this.R = new Path();
    }

    @Override // dq7
    public final void a(xn0 xn0Var, Canvas canvas, RectF rectF, float f) {
        if (canvas.isHardwareAccelerated()) {
            canvas.save();
            this.R.rewind();
            this.R.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.clipPath(this.R);
            canvas.translate(0.0f, 0.0f);
            xn0Var.b(canvas, true);
            canvas.restore();
        }
    }
}
