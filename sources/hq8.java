// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class hq8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lq8 b;

    public /* synthetic */ hq8(lq8 lq8Var, byte b) {
        this.a = b;
        this.b = lq8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lq8 lq8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (lq8Var.getParent() != null) {
                    ((ViewGroup) lq8Var.getParent()).removeView(lq8Var);
                    break;
                }
                break;
            case 1:
                if (lq8Var.getParent() != null) {
                    ((ViewGroup) lq8Var.getParent()).removeView(lq8Var);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                if (lq8Var.getParent() != null) {
                    ((ViewGroup) lq8Var.getParent()).removeView(lq8Var);
                    break;
                }
                break;
        }
    }
}
