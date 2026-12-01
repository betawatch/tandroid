// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class rs4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ss4 b;

    public /* synthetic */ rs4(ss4 ss4Var, byte b) {
        this.a = b;
        this.b = ss4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ss4 ss4Var = this.b;
        switch (b) {
            case 0:
                or7.f(ss4Var.r.a).j(ss4Var.f);
                ss4Var.requestLayout();
                break;
            default:
                ss4Var.d = null;
                ss4Var.a = null;
                ss4Var.b = false;
                break;
        }
    }
}
