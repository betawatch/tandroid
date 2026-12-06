// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class gib extends fo7 {
    private final Path O;
    public final /* synthetic */ kjb P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gib(kjb kjbVar, Activity activity, b83 b83Var, wm0 wm0Var) {
        super(activity, b83Var, wm0Var);
        this.P = kjbVar;
        this.O = new Path();
    }

    @Override // fo7
    public final void a(an0 an0Var, Canvas canvas, RectF rectF, float f) {
        if (canvas.isHardwareAccelerated()) {
            canvas.save();
            this.O.rewind();
            this.O.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.clipPath(this.O);
            canvas.translate(0.0f, 0.0f);
            an0Var.b(canvas, true);
            canvas.restore();
        }
    }
}
