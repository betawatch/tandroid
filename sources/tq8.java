// default package

import android.graphics.Canvas;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class tq8 implements ab5, io0 {
    public final wo0 a;
    public final /* synthetic */ PhotoViewer b;

    public tq8(PhotoViewer photoViewer) {
        this.b = photoViewer;
        this.a = new wo0(photoViewer.f0, photoViewer.i0, 0, false);
    }

    @Override // io0
    public final ho0 b() {
        ho0 ho0Var = new ho0(this, this, this);
        this.b.d0.add(ho0Var);
        return ho0Var;
    }

    @Override // ab5
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        this.b.Q(canvas, this.a, -14277082, 855638016, false, true, true);
        canvas.drawColor(637534208);
        canvas.restore();
    }

    @Override // io0
    public final void c(ho0 ho0Var) {
    }
}
