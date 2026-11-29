// default package

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class meb extends neb {
    public final /* synthetic */ xh3 g;
    public final /* synthetic */ float h;

    public meb(xh3 xh3Var, float f) {
        this.g = xh3Var;
        this.h = f;
    }

    @Override // neb
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        xh3 xh3Var = this.g;
        float f2 = this.h;
        xh3Var.c(canvas, f2, f2, pow);
    }

    @Override // neb
    public final void e() {
        xh3 xh3Var = this.g;
        xh3Var.post(new wh3(xh3Var, (byte) 1));
    }

    @Override // neb
    public final void f(boolean z) {
        xh3 xh3Var = this.g;
        xh3Var.x = true;
        xh3Var.invalidate();
        if (z) {
            xh3Var.getLocationInWindow(new int[2]);
            LaunchActivity.a0((xh3Var.getWidth() / 2.0f) + r5[0], (xh3Var.getHeight() / 2.0f) + r5[1], 1.0f);
        }
    }
}
