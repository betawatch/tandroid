// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class o18 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s99 b;

    public /* synthetic */ o18(s99 s99Var, byte b) {
        this.a = b;
        this.b = s99Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s99 s99Var = this.b;
        switch (b) {
            case 0:
                pl.D2(s99Var);
                break;
            case 1:
                super.onAnimationEnd(animator);
                s99Var.M0.e();
                break;
            default:
                super.onAnimationEnd(animator);
                s99Var.R = null;
                s99Var.o0 = 0.0f;
                s99Var.m0 = null;
                s99Var.invalidate();
                break;
        }
    }
}
