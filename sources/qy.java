// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class qy extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w22 b;

    public /* synthetic */ qy(w22 w22Var, byte b) {
        this.a = b;
        this.b = w22Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        w22 w22Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = w22Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    w22Var.y = null;
                    w22Var.E = (byte) 0;
                    break;
                }
                break;
            case 1:
            default:
                super.onAnimationCancel(animator);
                break;
            case 2:
                AnimatorSet animatorSet2 = w22Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    w22Var.y = null;
                    w22Var.E = (byte) 0;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        nva nvaVar;
        byte b = this.a;
        w22 w22Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = w22Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    w22Var.y = null;
                    w22Var.E = (byte) 0;
                    ol.d3(new c1(this, (byte) 28));
                }
                es7.e().k(100, 512);
                break;
            case 1:
                if (w22Var.A3 == animator) {
                    w22Var.A3 = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = w22Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator) && (nvaVar = w22Var.R3) != null && !nvaVar.f) {
                    po1 po1Var = w22Var.T3;
                    w22Var.T3 = null;
                    if (po1Var != null) {
                        po1Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
