// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class q18 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c28 b;

    public /* synthetic */ q18(c28 c28Var, byte b) {
        this.a = b;
        this.b = c28Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        c28 c28Var = this.b;
        switch (b) {
            case 0:
                c28Var.V1 = 0.0f;
                c28Var.T1.setAlpha(1.0f);
                c28Var.T1.setVisibility(8);
                c28Var.T1.k();
                break;
            case 1:
                c28Var.n2.setTranslationY(0.0f);
                break;
            default:
                c28Var.q2 = false;
                c28Var.n2.setTranslationY(0.0f);
                c28Var.v0();
                break;
        }
    }
}
