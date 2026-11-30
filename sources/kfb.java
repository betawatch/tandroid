// default package

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class kfb extends lfb {
    public final /* synthetic */ ah3 g;
    public final /* synthetic */ float h;

    public kfb(ah3 ah3Var, float f) {
        this.g = ah3Var;
        this.h = f;
    }

    @Override // lfb
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        ah3 ah3Var = this.g;
        float f2 = this.h;
        ah3Var.c(canvas, f2, f2, pow);
    }

    @Override // lfb
    public final void e() {
        ah3 ah3Var = this.g;
        ah3Var.post(new zg3(ah3Var, (byte) 1));
    }

    @Override // lfb
    public final void f(boolean z) {
        ah3 ah3Var = this.g;
        ah3Var.x = true;
        ah3Var.invalidate();
        if (z) {
            ah3Var.getLocationInWindow(new int[2]);
            LaunchActivity.a0((ah3Var.getWidth() / 2.0f) + r5[0], (ah3Var.getHeight() / 2.0f) + r5[1], 1.0f);
        }
    }
}
