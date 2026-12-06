// default package

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ejb extends fjb {
    public final /* synthetic */ si3 g;
    public final /* synthetic */ float h;

    public ejb(si3 si3Var, float f) {
        this.g = si3Var;
        this.h = f;
    }

    @Override // fjb
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        si3 si3Var = this.g;
        float f2 = this.h;
        si3Var.c(canvas, f2, f2, pow);
    }

    @Override // fjb
    public final void e() {
        si3 si3Var = this.g;
        si3Var.post(new ri3(si3Var, (byte) 1));
    }

    @Override // fjb
    public final void f(boolean z) {
        si3 si3Var = this.g;
        si3Var.x = true;
        si3Var.invalidate();
        if (z) {
            si3Var.getLocationInWindow(new int[2]);
            LaunchActivity.a0((si3Var.getWidth() / 2.0f) + r5[0], (si3Var.getHeight() / 2.0f) + r5[1], 1.0f);
        }
    }
}
