// default package

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class ltb extends mtb {
    public final /* synthetic */ yl3 g;
    public final /* synthetic */ float h;

    public ltb(yl3 yl3Var, float f) {
        this.g = yl3Var;
        this.h = f;
    }

    @Override // mtb
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        yl3 yl3Var = this.g;
        float f2 = this.h;
        yl3Var.c(canvas, f2, f2, pow);
    }

    @Override // mtb
    public final void e() {
        yl3 yl3Var = this.g;
        yl3Var.post(new xl3(yl3Var, (byte) 1));
    }

    @Override // mtb
    public final void f(boolean z) {
        yl3 yl3Var = this.g;
        yl3Var.x = true;
        yl3Var.invalidate();
        if (z) {
            yl3Var.getLocationInWindow(new int[2]);
            LaunchActivity.a0((yl3Var.getWidth() / 2.0f) + r5[0], (yl3Var.getHeight() / 2.0f) + r5[1], 1.0f);
        }
    }
}
