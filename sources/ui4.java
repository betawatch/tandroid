// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ui4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aj4 b;

    public /* synthetic */ ui4(aj4 aj4Var, byte b) {
        this.a = b;
        this.b = aj4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        aj4 aj4Var = this.b;
        switch (b) {
            case 0:
                if (aj4Var.D0 == animator) {
                    aj4Var.D0 = null;
                    break;
                }
                break;
            default:
                aj4Var.W = aj4Var.e0;
                aj4Var.d0 = aj4Var.h0;
                aj4Var.a0 = aj4Var.f0;
                aj4Var.b0 = aj4Var.g0;
                aj4Var.e0 = -1;
                aj4Var.f0 = -1;
                aj4Var.g0 = -1;
                aj4Var.h0 = -1;
                break;
        }
    }
}
