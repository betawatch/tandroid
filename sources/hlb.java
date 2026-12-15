// default package

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class hlb extends ilb {
    public final /* synthetic */ jj3 g;
    public final /* synthetic */ float h;

    public hlb(jj3 jj3Var, float f) {
        this.g = jj3Var;
        this.h = f;
    }

    @Override // ilb
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        jj3 jj3Var = this.g;
        float f2 = this.h;
        jj3Var.c(canvas, f2, f2, pow);
    }

    @Override // ilb
    public final void e() {
        jj3 jj3Var = this.g;
        jj3Var.post(new ij3(jj3Var, (byte) 1));
    }

    @Override // ilb
    public final void f(boolean z) {
        jj3 jj3Var = this.g;
        jj3Var.x = true;
        jj3Var.invalidate();
        if (z) {
            jj3Var.getLocationInWindow(new int[2]);
            LaunchActivity.a0((jj3Var.getWidth() / 2.0f) + r5[0], (jj3Var.getHeight() / 2.0f) + r5[1], 1.0f);
        }
    }
}
