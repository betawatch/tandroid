// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class hub extends hx7 {
    private final Path R;
    public final /* synthetic */ lvb S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hub(lvb lvbVar, Activity activity, ua3 ua3Var, po0 po0Var) {
        super(activity, ua3Var, po0Var);
        this.S = lvbVar;
        this.R = new Path();
    }

    @Override // hx7
    public final void a(to0 to0Var, Canvas canvas, RectF rectF, float f) {
        if (canvas.isHardwareAccelerated()) {
            canvas.save();
            this.R.rewind();
            this.R.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.clipPath(this.R);
            canvas.translate(0.0f, 0.0f);
            to0Var.b(canvas, true);
            canvas.restore();
        }
    }
}
