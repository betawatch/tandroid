// default package

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class oub extends pub {
    public final /* synthetic */ bn3 g;
    public final /* synthetic */ float h;

    public oub(bn3 bn3Var, float f) {
        this.g = bn3Var;
        this.h = f;
    }

    @Override // pub
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        bn3 bn3Var = this.g;
        float f2 = this.h;
        bn3Var.c(canvas, f2, f2, pow);
    }

    @Override // pub
    public final void e() {
        bn3 bn3Var = this.g;
        bn3Var.post(new an3(bn3Var, (byte) 1));
    }

    @Override // pub
    public final void f(boolean z) {
        bn3 bn3Var = this.g;
        bn3Var.x = true;
        bn3Var.invalidate();
        if (z) {
            bn3Var.getLocationInWindow(new int[2]);
            LaunchActivity.b0((bn3Var.getWidth() / 2.0f) + r5[0], (bn3Var.getHeight() / 2.0f) + r5[1], 1.0f);
        }
    }
}
