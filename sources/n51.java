// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class n51 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o51 b;

    public /* synthetic */ n51(o51 o51Var, byte b) {
        this.a = b;
        this.b = o51Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o51 o51Var = this.b;
        switch (b) {
            case 0:
                o51Var.N = false;
                o51Var.e.t(null, false, true);
                break;
            default:
                o51Var.U = 1.0f;
                o51Var.invalidate();
                break;
        }
    }
}
