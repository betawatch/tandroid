// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ug5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg5 b;

    public /* synthetic */ ug5(wg5 wg5Var, byte b) {
        this.a = b;
        this.b = wg5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wg5 wg5Var = this.b;
        switch (b) {
            case 0:
                wg5Var.F = false;
                wg5Var.invalidate();
                break;
            case 1:
                vg5 vg5Var = wg5Var.b0;
                float f = wg5Var.W ? 0.0f : 1.0f;
                wg5Var.a0 = f;
                vg5Var.setAlpha(f);
                vg5Var.setVisibility(wg5Var.W ? 8 : 0);
                wg5Var.a.invalidate();
                break;
            case 2:
                super.onAnimationEnd(animator);
                wg5Var.H0 = null;
                sg5 sg5Var = wg5Var.a;
                sg5Var.setRotationY(0.0f);
                if (!wg5Var.I0) {
                    sg5Var.d.a();
                    break;
                }
                break;
            case 3:
                wg5Var.F = false;
                break;
            default:
                wg5Var.F = false;
                break;
        }
    }
}
