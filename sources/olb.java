// default package

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class olb extends plb {
    public final /* synthetic */ kj3 g;
    public final /* synthetic */ float h;

    public olb(kj3 kj3Var, float f) {
        this.g = kj3Var;
        this.h = f;
    }

    @Override // plb
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        kj3 kj3Var = this.g;
        float f2 = this.h;
        kj3Var.c(canvas, f2, f2, pow);
    }

    @Override // plb
    public final void e() {
        kj3 kj3Var = this.g;
        kj3Var.post(new jj3(kj3Var, (byte) 1));
    }

    @Override // plb
    public final void f(boolean z) {
        kj3 kj3Var = this.g;
        kj3Var.x = true;
        kj3Var.invalidate();
        if (z) {
            kj3Var.getLocationInWindow(new int[2]);
            LaunchActivity.a0((kj3Var.getWidth() / 2.0f) + r5[0], (kj3Var.getHeight() / 2.0f) + r5[1], 1.0f);
        }
    }
}
