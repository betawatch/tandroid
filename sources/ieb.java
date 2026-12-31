// default package

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ieb extends jeb {
    public final /* synthetic */ ii3 g;
    public final /* synthetic */ float h;

    public ieb(ii3 ii3Var, float f) {
        this.g = ii3Var;
        this.h = f;
    }

    @Override // jeb
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        ii3 ii3Var = this.g;
        float f2 = this.h;
        ii3Var.c(canvas, f2, f2, pow);
    }

    @Override // jeb
    public final void e() {
        ii3 ii3Var = this.g;
        ii3Var.post(new hi3(ii3Var, (byte) 1));
    }

    @Override // jeb
    public final void f(boolean z) {
        ii3 ii3Var = this.g;
        ii3Var.x = true;
        ii3Var.invalidate();
        if (z) {
            ii3Var.getLocationInWindow(new int[2]);
            LaunchActivity.b0((ii3Var.getWidth() / 2.0f) + r5[0], (ii3Var.getHeight() / 2.0f) + r5[1], 1.0f);
        }
    }
}
