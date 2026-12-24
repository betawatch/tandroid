// default package

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class snb extends tnb {
    public final /* synthetic */ jj3 g;
    public final /* synthetic */ float h;

    public snb(jj3 jj3Var, float f) {
        this.g = jj3Var;
        this.h = f;
    }

    @Override // tnb
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        jj3 jj3Var = this.g;
        float f2 = this.h;
        jj3Var.c(canvas, f2, f2, pow);
    }

    @Override // tnb
    public final void e() {
        jj3 jj3Var = this.g;
        jj3Var.post(new ij3(jj3Var, (byte) 1));
    }

    @Override // tnb
    public final void f(boolean z) {
        jj3 jj3Var = this.g;
        jj3Var.x = true;
        jj3Var.invalidate();
        if (z) {
            jj3Var.getLocationInWindow(new int[2]);
            LaunchActivity.b0((jj3Var.getWidth() / 2.0f) + r5[0], (jj3Var.getHeight() / 2.0f) + r5[1], 1.0f);
        }
    }
}
