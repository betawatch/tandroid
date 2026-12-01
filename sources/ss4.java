// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ss4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ts4 b;

    public /* synthetic */ ss4(ts4 ts4Var, byte b) {
        this.a = b;
        this.b = ts4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ts4 ts4Var = this.b;
        switch (b) {
            case 0:
                nr7.f(ts4Var.r.a).j(ts4Var.f);
                ts4Var.requestLayout();
                break;
            default:
                ts4Var.d = null;
                ts4Var.a = null;
                ts4Var.b = false;
                break;
        }
    }
}
