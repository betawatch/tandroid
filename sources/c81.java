// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class c81 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d81 b;

    public /* synthetic */ c81(d81 d81Var, byte b) {
        this.a = b;
        this.b = d81Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        d81 d81Var = this.b;
        switch (b) {
            case 0:
                d81Var.Q = false;
                d81Var.e.t(null, false, true);
                break;
            default:
                d81Var.a0 = 1.0f;
                d81Var.invalidate();
                break;
        }
    }
}
