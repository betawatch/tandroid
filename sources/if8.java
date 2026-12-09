// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class if8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lf8 b;

    public /* synthetic */ if8(lf8 lf8Var, byte b) {
        this.a = b;
        this.b = lf8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lf8 lf8Var = this.b;
        switch (b) {
            case 0:
                lf8Var.s1 = null;
                break;
            default:
                lf8Var.t1 = null;
                break;
        }
    }
}
