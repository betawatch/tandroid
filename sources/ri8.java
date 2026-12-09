// default package

import android.graphics.Canvas;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ri8 implements q45, rm0 {
    public final fn0 a;
    public final /* synthetic */ PhotoViewer b;

    public ri8(PhotoViewer photoViewer) {
        this.b = photoViewer;
        this.a = new fn0(photoViewer.c0, photoViewer.f0, 0, false);
    }

    @Override // q45
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        this.b.Q(canvas, this.a, -14277082, 855638016, false, true, true);
        canvas.drawColor(637534208);
        canvas.restore();
    }

    @Override // rm0
    public final qm0 b() {
        qm0 qm0Var = new qm0(this, this, this);
        this.b.a0.add(qm0Var);
        return qm0Var;
    }

    @Override // rm0
    public final void c(qm0 qm0Var) {
    }
}
