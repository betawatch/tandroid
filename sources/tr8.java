// default package

import android.graphics.Canvas;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class tr8 implements cb5, jo0 {
    public final xo0 a;
    public final /* synthetic */ PhotoViewer b;

    public tr8(PhotoViewer photoViewer) {
        this.b = photoViewer;
        this.a = new xo0(photoViewer.f0, photoViewer.i0, 0, false);
    }

    @Override // jo0
    public final io0 b() {
        io0 io0Var = new io0(this, this, this);
        this.b.d0.add(io0Var);
        return io0Var;
    }

    @Override // cb5
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        this.b.Q(canvas, this.a, -14277082, 855638016, false, true, true);
        canvas.drawColor(637534208);
        canvas.restore();
    }

    @Override // jo0
    public final void c(io0 io0Var) {
    }
}
