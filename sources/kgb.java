// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class kgb extends on7 {
    private final Path O;
    public final /* synthetic */ ohb P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kgb(ohb ohbVar, Activity activity, w73 w73Var, qm0 qm0Var) {
        super(activity, w73Var, qm0Var);
        this.P = ohbVar;
        this.O = new Path();
    }

    @Override // on7
    public final void a(um0 um0Var, Canvas canvas, RectF rectF, float f) {
        if (canvas.isHardwareAccelerated()) {
            canvas.save();
            this.O.rewind();
            this.O.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.clipPath(this.O);
            canvas.translate(0.0f, 0.0f);
            um0Var.b(canvas, true);
            canvas.restore();
        }
    }
}
