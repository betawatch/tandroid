// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class rc2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yc2 b;

    public /* synthetic */ rc2(yc2 yc2Var, byte b) {
        this.a = b;
        this.b = yc2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yc2 yc2Var = this.b;
        switch (b) {
            case 0:
                yc2Var.Q5.O0 = true;
                yc2Var.invalidate();
                break;
            default:
                yc2Var.setSelectedBackgroundProgress(0.0f);
                break;
        }
    }
}
