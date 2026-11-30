// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class fdb extends wk7 {
    private final Path O;
    public final /* synthetic */ jeb P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fdb(jeb jebVar, Activity activity, g63 g63Var, tl0 tl0Var) {
        super(activity, g63Var, tl0Var);
        this.P = jebVar;
        this.O = new Path();
    }

    @Override // wk7
    public final void a(xl0 xl0Var, Canvas canvas, RectF rectF, float f) {
        if (canvas.isHardwareAccelerated()) {
            canvas.save();
            this.O.rewind();
            this.O.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.clipPath(this.O);
            canvas.translate(0.0f, 0.0f);
            xl0Var.b(canvas, true);
            canvas.restore();
        }
    }
}
