// default package

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class deb extends eeb {
    public final /* synthetic */ xg3 g;
    public final /* synthetic */ float h;

    public deb(xg3 xg3Var, float f) {
        this.g = xg3Var;
        this.h = f;
    }

    @Override // eeb
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        xg3 xg3Var = this.g;
        float f2 = this.h;
        xg3Var.c(canvas, f2, f2, pow);
    }

    @Override // eeb
    public final void e() {
        xg3 xg3Var = this.g;
        xg3Var.post(new wg3(xg3Var, (byte) 1));
    }

    @Override // eeb
    public final void f(boolean z) {
        xg3 xg3Var = this.g;
        xg3Var.x = true;
        xg3Var.invalidate();
        if (z) {
            xg3Var.getLocationInWindow(new int[2]);
            LaunchActivity.a0((xg3Var.getWidth() / 2.0f) + r5[0], (xg3Var.getHeight() / 2.0f) + r5[1], 1.0f);
        }
    }
}
