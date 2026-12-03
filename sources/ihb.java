// default package

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class ihb extends jhb {
    public final /* synthetic */ ni3 g;
    public final /* synthetic */ float h;

    public ihb(ni3 ni3Var, float f) {
        this.g = ni3Var;
        this.h = f;
    }

    @Override // jhb
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        ni3 ni3Var = this.g;
        float f2 = this.h;
        ni3Var.c(canvas, f2, f2, pow);
    }

    @Override // jhb
    public final void e() {
        ni3 ni3Var = this.g;
        ni3Var.post(new mi3(ni3Var, (byte) 1));
    }

    @Override // jhb
    public final void f(boolean z) {
        ni3 ni3Var = this.g;
        ni3Var.x = true;
        ni3Var.invalidate();
        if (z) {
            ni3Var.getLocationInWindow(new int[2]);
            LaunchActivity.a0((ni3Var.getWidth() / 2.0f) + r5[0], (ni3Var.getHeight() / 2.0f) + r5[1], 1.0f);
        }
    }
}
