// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class h98 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i98 b;

    public /* synthetic */ h98(i98 i98Var, byte b) {
        this.a = b;
        this.b = i98Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i98 i98Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) i98Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    i98Var.e = null;
                    break;
                }
                break;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) i98Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    i98Var.e = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) i98Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    i98Var.e = null;
                    break;
                }
                break;
        }
    }
}
