// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qw4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tw4 b;

    public /* synthetic */ qw4(tw4 tw4Var, byte b) {
        this.a = b;
        this.b = tw4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tw4 tw4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                tw4Var.b.d = 0.0f;
                tw4Var.e0 = null;
                tw4Var.j(tw4Var.M);
                break;
            case 1:
                super.onAnimationEnd(animator);
                tw4Var.b.d = 0.0f;
                tw4Var.e0 = null;
                tw4Var.j(tw4Var.M);
                break;
            case 2:
                super.onAnimationEnd(animator);
                tw4Var.b.d = 0.0f;
                tw4Var.e0 = null;
                tw4Var.j(tw4Var.M);
                break;
            default:
                super.onAnimationEnd(animator);
                tw4Var.b.d = 0.0f;
                tw4Var.e0 = null;
                tw4Var.j(tw4Var.M);
                break;
        }
    }
}
