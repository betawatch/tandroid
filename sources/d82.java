// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class d82 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v82 b;

    public /* synthetic */ d82(v82 v82Var, byte b) {
        this.a = b;
        this.b = v82Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v82 v82Var = this.b;
        switch (b) {
            case 0:
                v82Var.Q.setTranslationY(0.0f);
                break;
            case 1:
                v82Var.Q.setTranslationY(0.0f);
                break;
            default:
                v82Var.r1 = false;
                v82Var.Q.setTranslationY(0.0f);
                v82Var.o0();
                break;
        }
    }
}
