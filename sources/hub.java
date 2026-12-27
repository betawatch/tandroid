// default package

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class hub extends iub {
    public final /* synthetic */ vm3 g;
    public final /* synthetic */ float h;

    public hub(vm3 vm3Var, float f) {
        this.g = vm3Var;
        this.h = f;
    }

    @Override // iub
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        vm3 vm3Var = this.g;
        float f2 = this.h;
        vm3Var.c(canvas, f2, f2, pow);
    }

    @Override // iub
    public final void e() {
        vm3 vm3Var = this.g;
        vm3Var.post(new um3(vm3Var, (byte) 1));
    }

    @Override // iub
    public final void f(boolean z) {
        vm3 vm3Var = this.g;
        vm3Var.x = true;
        vm3Var.invalidate();
        if (z) {
            vm3Var.getLocationInWindow(new int[2]);
            LaunchActivity.b0((vm3Var.getWidth() / 2.0f) + r5[0], (vm3Var.getHeight() / 2.0f) + r5[1], 1.0f);
        }
    }
}
