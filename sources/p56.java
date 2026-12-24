// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class p56 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y56 b;

    public /* synthetic */ p56(y56 y56Var, byte b) {
        this.a = b;
        this.b = y56Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y56 y56Var = this.b;
        switch (b) {
            case 0:
                y56Var.L1.setTranslationY(0.0f);
                break;
            default:
                y56Var.O1 = false;
                y56Var.L1.setTranslationY(0.0f);
                y56Var.e0();
                break;
        }
    }
}
