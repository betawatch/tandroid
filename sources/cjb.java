// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class cjb extends mp7 {
    private final Path O;
    public final /* synthetic */ gkb P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cjb(gkb gkbVar, Activity activity, g83 g83Var, bn0 bn0Var) {
        super(activity, g83Var, bn0Var);
        this.P = gkbVar;
        this.O = new Path();
    }

    @Override // mp7
    public final void a(fn0 fn0Var, Canvas canvas, RectF rectF, float f) {
        if (canvas.isHardwareAccelerated()) {
            canvas.save();
            this.O.rewind();
            this.O.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.clipPath(this.O);
            canvas.translate(0.0f, 0.0f);
            fn0Var.b(canvas, true);
            canvas.restore();
        }
    }
}
