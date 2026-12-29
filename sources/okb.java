// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class okb extends ir7 {
    private final Path R;
    public final /* synthetic */ rlb S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public okb(rlb rlbVar, Activity activity, y73 y73Var, tn0 tn0Var) {
        super(activity, y73Var, tn0Var);
        this.S = rlbVar;
        this.R = new Path();
    }

    @Override // ir7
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
