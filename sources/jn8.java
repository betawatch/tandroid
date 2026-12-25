// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jn8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mn8 b;

    public /* synthetic */ jn8(mn8 mn8Var, byte b) {
        this.a = b;
        this.b = mn8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mn8 mn8Var = this.b;
        switch (b) {
            case 0:
                mn8Var.v1 = null;
                break;
            default:
                mn8Var.w1 = null;
                break;
        }
    }
}
