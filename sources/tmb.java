// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class tmb extends dr7 {
    private final Path O;
    public final /* synthetic */ xnb P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tmb(xnb xnbVar, Activity activity, n83 n83Var, an0 an0Var) {
        super(activity, n83Var, an0Var);
        this.P = xnbVar;
        this.O = new Path();
    }

    @Override // dr7
    public final void a(en0 en0Var, Canvas canvas, RectF rectF, float f) {
        if (canvas.isHardwareAccelerated()) {
            canvas.save();
            this.O.rewind();
            this.O.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.clipPath(this.O);
            canvas.translate(0.0f, 0.0f);
            en0Var.b(canvas, true);
            canvas.restore();
        }
    }
}
