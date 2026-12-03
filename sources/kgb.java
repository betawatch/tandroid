// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class kgb extends on7 {
    private final Path O;
    public final /* synthetic */ ohb P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kgb(ohb ohbVar, Activity activity, x73 x73Var, rm0 rm0Var) {
        super(activity, x73Var, rm0Var);
        this.P = ohbVar;
        this.O = new Path();
    }

    @Override // on7
    public final void a(vm0 vm0Var, Canvas canvas, RectF rectF, float f) {
        if (canvas.isHardwareAccelerated()) {
            canvas.save();
            this.O.rewind();
            this.O.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.clipPath(this.O);
            canvas.translate(0.0f, 0.0f);
            vm0Var.b(canvas, true);
            canvas.restore();
        }
    }
}
