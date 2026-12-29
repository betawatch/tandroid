// default package

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class mlb extends nlb {
    public final /* synthetic */ zj3 g;
    public final /* synthetic */ float h;

    public mlb(zj3 zj3Var, float f) {
        this.g = zj3Var;
        this.h = f;
    }

    @Override // nlb
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        zj3 zj3Var = this.g;
        float f2 = this.h;
        zj3Var.c(canvas, f2, f2, pow);
    }

    @Override // nlb
    public final void e() {
        zj3 zj3Var = this.g;
        zj3Var.post(new yj3(zj3Var, (byte) 1));
    }

    @Override // nlb
    public final void f(boolean z) {
        zj3 zj3Var = this.g;
        zj3Var.x = true;
        zj3Var.invalidate();
        if (z) {
            zj3Var.getLocationInWindow(new int[2]);
            LaunchActivity.b0((zj3Var.getWidth() / 2.0f) + r5[0], (zj3Var.getHeight() / 2.0f) + r5[1], 1.0f);
        }
    }
}
