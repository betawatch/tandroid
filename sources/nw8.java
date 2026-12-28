// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class nw8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rw8 b;

    public /* synthetic */ nw8(rw8 rw8Var, byte b) {
        this.a = b;
        this.b = rw8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rw8 rw8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (rw8Var.getParent() != null) {
                    ((ViewGroup) rw8Var.getParent()).removeView(rw8Var);
                    break;
                }
                break;
            case 1:
                if (rw8Var.getParent() != null) {
                    ((ViewGroup) rw8Var.getParent()).removeView(rw8Var);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                if (rw8Var.getParent() != null) {
                    ((ViewGroup) rw8Var.getParent()).removeView(rw8Var);
                    break;
                }
                break;
        }
    }
}
