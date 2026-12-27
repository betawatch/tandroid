// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class otd extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jud b;

    public /* synthetic */ otd(jud judVar, byte b) {
        this.a = b;
        this.b = judVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jud judVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                judVar.C0.invalidate();
                judVar.B0[1].setVisibility(8);
                judVar.h2 = null;
                break;
            case 1:
                judVar.G0 = null;
                break;
            case 2:
                if (judVar.I0.getTag() == null) {
                    judVar.I0.setVisibility(4);
                }
                judVar.M0 = null;
                break;
            case 3:
                if (judVar.J0.getTag() == null) {
                    judVar.J0.setVisibility(4);
                }
                judVar.N0 = null;
                break;
            case 4:
                ek1 ek1Var = judVar.m2;
                if (ek1Var != null) {
                    if (ek1Var.getParent() != null) {
                        ((ViewGroup) judVar.m2.getParent()).removeView(judVar.m2);
                    }
                    judVar.m2 = null;
                }
                judVar.o2 = null;
                super.onAnimationEnd(animator);
                break;
            default:
                if (!judVar.u1.a()) {
                    judVar.W1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
