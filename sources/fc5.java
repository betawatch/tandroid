// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fc5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ne5 b;
    public final /* synthetic */ nd5 c;

    public /* synthetic */ fc5(nd5 nd5Var, ne5 ne5Var, byte b) {
        this.a = b;
        this.c = nd5Var;
        this.b = ne5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nd5 nd5Var = this.c;
        ne5 ne5Var = this.b;
        switch (b) {
            case 0:
                if (ne5Var.getParent() != null) {
                    nd5Var.b.removeView(ne5Var);
                    break;
                }
                break;
            default:
                if (ne5Var.getParent() != null) {
                    nd5Var.b.removeView(ne5Var);
                    break;
                }
                break;
        }
    }
}
