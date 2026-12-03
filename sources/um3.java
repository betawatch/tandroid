// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class um3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pd9 b;
    public final /* synthetic */ nh3 c;
    public final /* synthetic */ rj3 d;

    public /* synthetic */ um3(rj3 rj3Var, pd9 pd9Var, nh3 nh3Var, byte b) {
        this.a = b;
        this.d = rj3Var;
        this.b = pd9Var;
        this.c = nh3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pd9 pd9Var = this.b;
        rj3 rj3Var = this.d;
        nh3 nh3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                nh3Var.setClipProgress(0.0f);
                nh3Var.setElevation(0.0f);
                rj3Var.d(pd9Var);
                rj3Var.x.remove(pd9Var);
                rj3Var.A();
                break;
            default:
                animator.removeAllListeners();
                nh3Var.setClipProgress(0.0f);
                nh3Var.setElevation(0.0f);
                rj3Var.d(pd9Var);
                rj3Var.x.remove(pd9Var);
                rj3Var.A();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        rj3 rj3Var = this.d;
        switch (b) {
            case 0:
                rj3Var.y();
                break;
            default:
                rj3Var.y();
                break;
        }
    }
}
