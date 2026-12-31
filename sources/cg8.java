// default package

import android.graphics.Canvas;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class cg8 implements b45, dn0 {
    public final rn0 a;
    public final /* synthetic */ PhotoViewer b;

    public cg8(PhotoViewer photoViewer) {
        this.b = photoViewer;
        this.a = new rn0(photoViewer.f0, photoViewer.i0, 0, false);
    }

    @Override // dn0
    public final cn0 b() {
        cn0 cn0Var = new cn0(this, this, this);
        this.b.d0.add(cn0Var);
        return cn0Var;
    }

    @Override // b45
    public final void f(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        this.b.O(canvas, this.a, -14277082, 855638016, false, true, true);
        canvas.drawColor(637534208);
        canvas.restore();
    }

    @Override // dn0
    public final void c(cn0 cn0Var) {
    }
}
