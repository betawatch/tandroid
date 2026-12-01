// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jd5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ld5 b;

    public /* synthetic */ jd5(ld5 ld5Var, byte b) {
        this.a = b;
        this.b = ld5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ld5 ld5Var = this.b;
        switch (b) {
            case 0:
                ld5Var.F = false;
                ld5Var.invalidate();
                break;
            case 1:
                kd5 kd5Var = ld5Var.b0;
                float f = ld5Var.W ? 0.0f : 1.0f;
                ld5Var.a0 = f;
                kd5Var.setAlpha(f);
                kd5Var.setVisibility(ld5Var.W ? 8 : 0);
                ld5Var.a.invalidate();
                break;
            case 2:
                super.onAnimationEnd(animator);
                ld5Var.H0 = null;
                hd5 hd5Var = ld5Var.a;
                hd5Var.setRotationY(0.0f);
                if (!ld5Var.I0) {
                    hd5Var.d.a();
                    break;
                }
                break;
            case 3:
                ld5Var.F = false;
                break;
            default:
                ld5Var.F = false;
                break;
        }
    }
}
