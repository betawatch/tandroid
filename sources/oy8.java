// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class oy8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy8 b;

    public /* synthetic */ oy8(sy8 sy8Var, byte b) {
        this.a = b;
        this.b = sy8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sy8 sy8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (sy8Var.getParent() != null) {
                    ((ViewGroup) sy8Var.getParent()).removeView(sy8Var);
                    break;
                }
                break;
            case 1:
                if (sy8Var.getParent() != null) {
                    ((ViewGroup) sy8Var.getParent()).removeView(sy8Var);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                if (sy8Var.getParent() != null) {
                    ((ViewGroup) sy8Var.getParent()).removeView(sy8Var);
                    break;
                }
                break;
        }
    }
}
