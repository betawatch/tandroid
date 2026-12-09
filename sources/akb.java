// default package

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class akb extends bkb {
    public final /* synthetic */ yi3 g;
    public final /* synthetic */ float h;

    public akb(yi3 yi3Var, float f) {
        this.g = yi3Var;
        this.h = f;
    }

    @Override // bkb
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        yi3 yi3Var = this.g;
        float f2 = this.h;
        yi3Var.c(canvas, f2, f2, pow);
    }

    @Override // bkb
    public final void e() {
        yi3 yi3Var = this.g;
        yi3Var.post(new xi3(yi3Var, (byte) 1));
    }

    @Override // bkb
    public final void f(boolean z) {
        yi3 yi3Var = this.g;
        yi3Var.x = true;
        yi3Var.invalidate();
        if (z) {
            yi3Var.getLocationInWindow(new int[2]);
            LaunchActivity.a0((yi3Var.getWidth() / 2.0f) + r5[0], (yi3Var.getHeight() / 2.0f) + r5[1], 1.0f);
        }
    }
}
