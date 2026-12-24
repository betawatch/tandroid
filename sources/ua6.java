// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ua6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ va6 b;
    public final /* synthetic */ wa6 c;

    public /* synthetic */ ua6(wa6 wa6Var, va6 va6Var, byte b) {
        this.a = b;
        this.c = wa6Var;
        this.b = va6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wa6 wa6Var = this.c;
        va6 va6Var = this.b;
        switch (b) {
            case 0:
                va6Var.f = null;
                wa6Var.a();
                break;
            default:
                va6Var.f = null;
                wa6Var.a();
                break;
        }
    }
}
