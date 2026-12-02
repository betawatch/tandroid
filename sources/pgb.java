// default package

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class pgb extends qgb {
    public final /* synthetic */ th3 g;
    public final /* synthetic */ float h;

    public pgb(th3 th3Var, float f) {
        this.g = th3Var;
        this.h = f;
    }

    @Override // qgb
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        th3 th3Var = this.g;
        float f2 = this.h;
        th3Var.c(canvas, f2, f2, pow);
    }

    @Override // qgb
    public final void e() {
        th3 th3Var = this.g;
        th3Var.post(new sh3(th3Var, (byte) 1));
    }

    @Override // qgb
    public final void f(boolean z) {
        th3 th3Var = this.g;
        th3Var.x = true;
        th3Var.invalidate();
        if (z) {
            th3Var.getLocationInWindow(new int[2]);
            LaunchActivity.a0((th3Var.getWidth() / 2.0f) + r5[0], (th3Var.getHeight() / 2.0f) + r5[1], 1.0f);
        }
    }
}
