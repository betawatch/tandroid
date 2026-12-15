// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class tw8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xw8 b;

    public /* synthetic */ tw8(xw8 xw8Var, byte b) {
        this.a = b;
        this.b = xw8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xw8 xw8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (xw8Var.getParent() != null) {
                    ((ViewGroup) xw8Var.getParent()).removeView(xw8Var);
                    break;
                }
                break;
            case 1:
                if (xw8Var.getParent() != null) {
                    ((ViewGroup) xw8Var.getParent()).removeView(xw8Var);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                if (xw8Var.getParent() != null) {
                    ((ViewGroup) xw8Var.getParent()).removeView(xw8Var);
                    break;
                }
                break;
        }
    }
}
