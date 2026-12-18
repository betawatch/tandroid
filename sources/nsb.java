// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class nsb extends aw7 {
    private final Path R;
    public final /* synthetic */ qtb S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nsb(qtb qtbVar, Activity activity, y93 y93Var, tn0 tn0Var) {
        super(activity, y93Var, tn0Var);
        this.S = qtbVar;
        this.R = new Path();
    }

    @Override // aw7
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
