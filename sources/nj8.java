// default package

import android.graphics.Canvas;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class nj8 implements e55, sm0 {
    public final gn0 a;
    public final /* synthetic */ PhotoViewer b;

    public nj8(PhotoViewer photoViewer) {
        this.b = photoViewer;
        this.a = new gn0(photoViewer.c0, photoViewer.f0, 0, false);
    }

    @Override // e55
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        this.b.Q(canvas, this.a, -14277082, 855638016, false, true, true);
        canvas.drawColor(637534208);
        canvas.restore();
    }

    @Override // sm0
    public final rm0 b() {
        rm0 rm0Var = new rm0(this, this, this);
        this.b.a0.add(rm0Var);
        return rm0Var;
    }

    @Override // sm0
    public final void c(rm0 rm0Var) {
    }
}
