// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class it8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mt8 b;

    public /* synthetic */ it8(mt8 mt8Var, byte b) {
        this.a = b;
        this.b = mt8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mt8 mt8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (mt8Var.getParent() != null) {
                    ((ViewGroup) mt8Var.getParent()).removeView(mt8Var);
                    break;
                }
                break;
            case 1:
                if (mt8Var.getParent() != null) {
                    ((ViewGroup) mt8Var.getParent()).removeView(mt8Var);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                if (mt8Var.getParent() != null) {
                    ((ViewGroup) mt8Var.getParent()).removeView(mt8Var);
                    break;
                }
                break;
        }
    }
}
