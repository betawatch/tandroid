// default package

import android.graphics.Canvas;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fq8 implements t95, in0 {
    public final xn0 a;
    public final /* synthetic */ PhotoViewer b;

    public fq8(PhotoViewer photoViewer) {
        this.b = photoViewer;
        this.a = new xn0(photoViewer.f0, photoViewer.i0, 0, false);
    }

    @Override // in0
    public final hn0 b() {
        hn0 hn0Var = new hn0(this, this, this);
        this.b.d0.add(hn0Var);
        return hn0Var;
    }

    @Override // t95
    public final void t(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        this.b.P(canvas, this.a, -14277082, 855638016, false, true, true);
        canvas.drawColor(637534208);
        canvas.restore();
    }

    @Override // in0
    public final void c(hn0 hn0Var) {
    }
}
