// default package

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class ihb extends jhb {
    public final /* synthetic */ mi3 g;
    public final /* synthetic */ float h;

    public ihb(mi3 mi3Var, float f) {
        this.g = mi3Var;
        this.h = f;
    }

    @Override // jhb
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        mi3 mi3Var = this.g;
        float f2 = this.h;
        mi3Var.c(canvas, f2, f2, pow);
    }

    @Override // jhb
    public final void e() {
        mi3 mi3Var = this.g;
        mi3Var.post(new li3(mi3Var, (byte) 1));
    }

    @Override // jhb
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
