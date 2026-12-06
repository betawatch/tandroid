// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class p58 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q58 b;

    public /* synthetic */ p58(q58 q58Var, byte b) {
        this.a = b;
        this.b = q58Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q58 q58Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) q58Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    q58Var.e = null;
                    break;
                }
                break;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) q58Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    q58Var.e = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) q58Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    q58Var.e = null;
                    break;
                }
                break;
        }
    }
}
