// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rh3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yh3 b;

    public /* synthetic */ rh3(yh3 yh3Var, byte b) {
        this.a = b;
        this.b = yh3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yh3 yh3Var = this.b;
        switch (b) {
            case 0:
                yh3Var.V3 = 1.0f;
                yh3Var.Y3 = null;
                yh3Var.Z3 = null;
                yh3Var.a4 = null;
                yh3Var.invalidate();
                break;
            case 1:
                yh3Var.W3 = 1.0f;
                yh3Var.invalidate();
                break;
            default:
                int i = (yh3Var.S2 ? 1 : 0) + (yh3Var.Q2 ? 2 : 0) + (yh3Var.R2 ? 4 : 0);
                int i2 = yh3Var.v4;
                if (i2 != i) {
                    yh3Var.F(i2, i);
                } else {
                    yh3Var.z4 = false;
                    yh3Var.x4 = i2;
                }
                yh3Var.invalidate();
                break;
        }
    }
}
