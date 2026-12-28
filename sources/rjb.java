// default package

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class rjb extends sjb {
    public final /* synthetic */ yj3 g;
    public final /* synthetic */ float h;

    public rjb(yj3 yj3Var, float f) {
        this.g = yj3Var;
        this.h = f;
    }

    @Override // sjb
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        yj3 yj3Var = this.g;
        float f2 = this.h;
        yj3Var.c(canvas, f2, f2, pow);
    }

    @Override // sjb
    public final void e() {
        yj3 yj3Var = this.g;
        yj3Var.post(new xj3(yj3Var, (byte) 1));
    }

    @Override // sjb
    public final void f(boolean z) {
        yj3 yj3Var = this.g;
        yj3Var.x = true;
        yj3Var.invalidate();
        if (z) {
            yj3Var.getLocationInWindow(new int[2]);
            LaunchActivity.b0((yj3Var.getWidth() / 2.0f) + r5[0], (yj3Var.getHeight() / 2.0f) + r5[1], 1.0f);
        }
    }
}
