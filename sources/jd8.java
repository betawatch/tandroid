// default package

import android.graphics.Canvas;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jd8 implements f25, an0 {
    public final on0 a;
    public final /* synthetic */ PhotoViewer b;

    public jd8(PhotoViewer photoViewer) {
        this.b = photoViewer;
        this.a = new on0(photoViewer.f0, photoViewer.i0, 0, false);
    }

    @Override // an0
    public final zm0 b() {
        zm0 zm0Var = new zm0(this, this, this);
        this.b.d0.add(zm0Var);
        return zm0Var;
    }

    @Override // f25
    public final void f(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        this.b.Q(canvas, this.a, -14277082, 855638016, false, true, true);
        canvas.drawColor(637534208);
        canvas.restore();
    }

    @Override // an0
    public final void c(zm0 zm0Var) {
    }
}
