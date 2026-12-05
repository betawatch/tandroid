// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class tk8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uk8 b;

    public /* synthetic */ tk8(uk8 uk8Var, byte b) {
        this.a = b;
        this.b = uk8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uk8 uk8Var = this.b;
        switch (b) {
            case 0:
                uk8Var.h = false;
                uk8Var.a = uk8Var.c;
                uk8Var.invalidate();
                int i = uk8Var.K;
                if (i >= 0) {
                    uk8Var.b(i);
                    uk8Var.K = -1;
                    break;
                }
                break;
            default:
                uk8Var.n = false;
                uk8Var.h = false;
                uk8Var.invalidate();
                int i2 = uk8Var.K;
                if (i2 >= 0) {
                    uk8Var.b(i2);
                    uk8Var.K = -1;
                }
                uk8Var.a();
                break;
        }
    }
}
