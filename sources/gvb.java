// default package

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class gvb extends hvb {
    public final /* synthetic */ wm3 g;
    public final /* synthetic */ float h;

    public gvb(wm3 wm3Var, float f) {
        this.g = wm3Var;
        this.h = f;
    }

    @Override // hvb
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        wm3 wm3Var = this.g;
        float f2 = this.h;
        wm3Var.c(canvas, f2, f2, pow);
    }

    @Override // hvb
    public final void e() {
        wm3 wm3Var = this.g;
        wm3Var.post(new vm3(wm3Var, (byte) 1));
    }

    @Override // hvb
    public final void f(boolean z) {
        wm3 wm3Var = this.g;
        wm3Var.x = true;
        wm3Var.invalidate();
        if (z) {
            wm3Var.getLocationInWindow(new int[2]);
            LaunchActivity.b0((wm3Var.getWidth() / 2.0f) + r5[0], (wm3Var.getHeight() / 2.0f) + r5[1], 1.0f);
        }
    }
}
