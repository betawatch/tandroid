// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class tkb extends zp7 {
    private final Path O;
    public final /* synthetic */ xlb P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tkb(xlb xlbVar, Activity activity, s83 s83Var, cn0 cn0Var) {
        super(activity, s83Var, cn0Var);
        this.P = xlbVar;
        this.O = new Path();
    }

    @Override // zp7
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
