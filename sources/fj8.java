// default package

import android.graphics.Canvas;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fj8 implements u65, jn0 {
    public final xn0 a;
    public final /* synthetic */ PhotoViewer b;

    public fj8(PhotoViewer photoViewer) {
        this.b = photoViewer;
        this.a = new xn0(photoViewer.f0, photoViewer.i0, 0, false);
    }

    @Override // jn0
    public final in0 b() {
        in0 in0Var = new in0(this, this, this);
        this.b.d0.add(in0Var);
        return in0Var;
    }

    @Override // u65
    public final void n(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        this.b.P(canvas, this.a, -14277082, 855638016, false, true, true);
        canvas.drawColor(637534208);
        canvas.restore();
    }

    @Override // jn0
    public final void c(in0 in0Var) {
    }
}
