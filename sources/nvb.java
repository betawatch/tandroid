// default package

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class nvb extends ovb {
    public final /* synthetic */ dn3 g;
    public final /* synthetic */ float h;

    public nvb(dn3 dn3Var, float f) {
        this.g = dn3Var;
        this.h = f;
    }

    @Override // ovb
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        dn3 dn3Var = this.g;
        float f2 = this.h;
        dn3Var.c(canvas, f2, f2, pow);
    }

    @Override // ovb
    public final void e() {
        dn3 dn3Var = this.g;
        dn3Var.post(new cn3(dn3Var, (byte) 1));
    }

    @Override // ovb
    public final void f(boolean z) {
        dn3 dn3Var = this.g;
        dn3Var.x = true;
        dn3Var.invalidate();
        if (z) {
            dn3Var.getLocationInWindow(new int[2]);
            LaunchActivity.b0((dn3Var.getWidth() / 2.0f) + r5[0], (dn3Var.getHeight() / 2.0f) + r5[1], 1.0f);
        }
    }
}
