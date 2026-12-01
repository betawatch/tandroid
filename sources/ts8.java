// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ts8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xs8 b;

    public /* synthetic */ ts8(xs8 xs8Var, byte b) {
        this.a = b;
        this.b = xs8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xs8 xs8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (xs8Var.getParent() != null) {
                    ((ViewGroup) xs8Var.getParent()).removeView(xs8Var);
                    break;
                }
                break;
            case 1:
                if (xs8Var.getParent() != null) {
                    ((ViewGroup) xs8Var.getParent()).removeView(xs8Var);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                if (xs8Var.getParent() != null) {
                    ((ViewGroup) xs8Var.getParent()).removeView(xs8Var);
                    break;
                }
                break;
        }
    }
}
