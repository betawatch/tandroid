// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class et8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ it8 b;

    public /* synthetic */ et8(it8 it8Var, byte b) {
        this.a = b;
        this.b = it8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        it8 it8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (it8Var.getParent() != null) {
                    ((ViewGroup) it8Var.getParent()).removeView(it8Var);
                    break;
                }
                break;
            case 1:
                if (it8Var.getParent() != null) {
                    ((ViewGroup) it8Var.getParent()).removeView(it8Var);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                if (it8Var.getParent() != null) {
                    ((ViewGroup) it8Var.getParent()).removeView(it8Var);
                    break;
                }
                break;
        }
    }
}
