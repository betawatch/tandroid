// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class g49 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l49 b;

    public /* synthetic */ g49(l49 l49Var, byte b) {
        this.a = b;
        this.b = l49Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l49 l49Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (l49Var.getParent() != null) {
                    ((ViewGroup) l49Var.getParent()).removeView(l49Var);
                    break;
                }
                break;
            case 1:
                if (l49Var.getParent() != null) {
                    ((ViewGroup) l49Var.getParent()).removeView(l49Var);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                if (l49Var.getParent() != null) {
                    ((ViewGroup) l49Var.getParent()).removeView(l49Var);
                    break;
                }
                break;
        }
    }
}
