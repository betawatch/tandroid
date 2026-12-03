// default package

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class hhb extends ihb {
    public final /* synthetic */ mi3 g;
    public final /* synthetic */ float h;

    public hhb(mi3 mi3Var, float f) {
        this.g = mi3Var;
        this.h = f;
    }

    @Override // ihb
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        mi3 mi3Var = this.g;
        float f2 = this.h;
        mi3Var.c(canvas, f2, f2, pow);
    }

    @Override // ihb
    public final void e() {
        mi3 mi3Var = this.g;
        mi3Var.post(new li3(mi3Var, (byte) 1));
    }

    @Override // ihb
    public final void f(boolean z) {
        mi3 mi3Var = this.g;
        mi3Var.x = true;
        mi3Var.invalidate();
        if (z) {
            mi3Var.getLocationInWindow(new int[2]);
            LaunchActivity.a0((mi3Var.getWidth() / 2.0f) + r5[0], (mi3Var.getHeight() / 2.0f) + r5[1], 1.0f);
        }
    }
}
