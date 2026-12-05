// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class su8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu8 b;

    public /* synthetic */ su8(wu8 wu8Var, byte b) {
        this.a = b;
        this.b = wu8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wu8 wu8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (wu8Var.getParent() != null) {
                    ((ViewGroup) wu8Var.getParent()).removeView(wu8Var);
                    break;
                }
                break;
            case 1:
                if (wu8Var.getParent() != null) {
                    ((ViewGroup) wu8Var.getParent()).removeView(wu8Var);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                if (wu8Var.getParent() != null) {
                    ((ViewGroup) wu8Var.getParent()).removeView(wu8Var);
                    break;
                }
                break;
        }
    }
}
