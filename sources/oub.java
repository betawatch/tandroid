// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class oub extends lx7 {
    private final Path R;
    public final /* synthetic */ svb S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oub(svb svbVar, Activity activity, cb3 cb3Var, to0 to0Var) {
        super(activity, cb3Var, to0Var);
        this.S = svbVar;
        this.R = new Path();
    }

    @Override // lx7
    public final void a(xo0 xo0Var, Canvas canvas, RectF rectF, float f) {
        if (canvas.isHardwareAccelerated()) {
            canvas.save();
            this.R.rewind();
            this.R.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.clipPath(this.R);
            canvas.translate(0.0f, 0.0f);
            xo0Var.b(canvas, true);
            canvas.restore();
        }
    }
}
