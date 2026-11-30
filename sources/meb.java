// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class meb extends yl7 {
    private final Path O;
    public final /* synthetic */ qfb P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public meb(qfb qfbVar, Activity activity, j63 j63Var, tl0 tl0Var) {
        super(activity, j63Var, tl0Var);
        this.P = qfbVar;
        this.O = new Path();
    }

    @Override // yl7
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
