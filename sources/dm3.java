// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dm3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xa9 b;
    public final /* synthetic */ xg3 c;
    public final /* synthetic */ zi3 d;

    public /* synthetic */ dm3(zi3 zi3Var, xa9 xa9Var, xg3 xg3Var, byte b) {
        this.a = b;
        this.d = zi3Var;
        this.b = xa9Var;
        this.c = xg3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xa9 xa9Var = this.b;
        zi3 zi3Var = this.d;
        xg3 xg3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                xg3Var.setClipProgress(0.0f);
                xg3Var.setElevation(0.0f);
                zi3Var.d(xa9Var);
                zi3Var.x.remove(xa9Var);
                zi3Var.A();
                break;
            default:
                animator.removeAllListeners();
                xg3Var.setClipProgress(0.0f);
                xg3Var.setElevation(0.0f);
                zi3Var.d(xa9Var);
                zi3Var.x.remove(xa9Var);
                zi3Var.A();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        zi3 zi3Var = this.d;
        switch (b) {
            case 0:
                zi3Var.y();
                break;
            default:
                zi3Var.y();
                break;
        }
    }
}
