// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class f59 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k59 b;

    public /* synthetic */ f59(k59 k59Var, byte b) {
        this.a = b;
        this.b = k59Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k59 k59Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (k59Var.getParent() != null) {
                    ((ViewGroup) k59Var.getParent()).removeView(k59Var);
                    break;
                }
                break;
            case 1:
                if (k59Var.getParent() != null) {
                    ((ViewGroup) k59Var.getParent()).removeView(k59Var);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                if (k59Var.getParent() != null) {
                    ((ViewGroup) k59Var.getParent()).removeView(k59Var);
                    break;
                }
                break;
        }
    }
}
