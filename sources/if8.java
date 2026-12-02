// default package

import android.graphics.Canvas;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class if8 implements b25, vl0 {
    public final im0 a;
    public final /* synthetic */ PhotoViewer b;

    public if8(PhotoViewer photoViewer) {
        this.b = photoViewer;
        this.a = new im0(photoViewer.c0, photoViewer.f0, 0, false);
    }

    @Override // vl0
    public final ul0 b() {
        ul0 ul0Var = new ul0(this, this, this);
        this.b.a0.add(ul0Var);
        return ul0Var;
    }

    @Override // b25
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        this.b.Q(canvas, this.a, -14277082, 855638016, false, true, true);
        canvas.drawColor(637534208);
        canvas.restore();
    }

    @Override // vl0
    public final void c(ul0 ul0Var) {
    }
}
