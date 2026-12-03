// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ce5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ee5 b;

    public /* synthetic */ ce5(ee5 ee5Var, byte b) {
        this.a = b;
        this.b = ee5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ee5 ee5Var = this.b;
        switch (b) {
            case 0:
                ee5Var.F = false;
                ee5Var.invalidate();
                break;
            case 1:
                de5 de5Var = ee5Var.b0;
                float f = ee5Var.W ? 0.0f : 1.0f;
                ee5Var.a0 = f;
                de5Var.setAlpha(f);
                de5Var.setVisibility(ee5Var.W ? 8 : 0);
                ee5Var.a.invalidate();
                break;
            case 2:
                super.onAnimationEnd(animator);
                ee5Var.H0 = null;
                ae5 ae5Var = ee5Var.a;
                ae5Var.setRotationY(0.0f);
                if (!ee5Var.I0) {
                    ae5Var.d.a();
                    break;
                }
                break;
            case 3:
                ee5Var.F = false;
                break;
            default:
                ee5Var.F = false;
                break;
        }
    }
}
