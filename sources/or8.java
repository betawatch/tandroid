// default package

import android.graphics.Canvas;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class or8 implements wa5, fo0 {
    public final to0 a;
    public final /* synthetic */ PhotoViewer b;

    public or8(PhotoViewer photoViewer) {
        this.b = photoViewer;
        this.a = new to0(photoViewer.f0, photoViewer.i0, 0, false);
    }

    @Override // fo0
    public final eo0 b() {
        eo0 eo0Var = new eo0(this, this, this);
        this.b.d0.add(eo0Var);
        return eo0Var;
    }

    @Override // wa5
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        this.b.Q(canvas, this.a, -14277082, 855638016, false, true, true);
        canvas.drawColor(637534208);
        canvas.restore();
    }

    @Override // fo0
    public final void c(eo0 eo0Var) {
    }
}
