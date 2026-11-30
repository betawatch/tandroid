// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pr8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tr8 b;

    public /* synthetic */ pr8(tr8 tr8Var, byte b) {
        this.a = b;
        this.b = tr8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tr8 tr8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (tr8Var.getParent() != null) {
                    ((ViewGroup) tr8Var.getParent()).removeView(tr8Var);
                    break;
                }
                break;
            case 1:
                if (tr8Var.getParent() != null) {
                    ((ViewGroup) tr8Var.getParent()).removeView(tr8Var);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                if (tr8Var.getParent() != null) {
                    ((ViewGroup) tr8Var.getParent()).removeView(tr8Var);
                    break;
                }
                break;
        }
    }
}
