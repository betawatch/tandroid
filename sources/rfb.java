// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class rfb extends ym7 {
    private final Path O;
    public final /* synthetic */ vgb P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rfb(vgb vgbVar, Activity activity, d73 d73Var, em0 em0Var) {
        super(activity, d73Var, em0Var);
        this.P = vgbVar;
        this.O = new Path();
    }

    @Override // ym7
    public final void a(im0 im0Var, Canvas canvas, RectF rectF, float f) {
        if (canvas.isHardwareAccelerated()) {
            canvas.save();
            this.O.rewind();
            this.O.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.clipPath(this.O);
            canvas.translate(0.0f, 0.0f);
            im0Var.b(canvas, true);
            canvas.restore();
        }
    }
}
